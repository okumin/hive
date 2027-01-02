/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.hive;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.IntConsumer;
import java.util.stream.Collectors;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hive.metastore.MetaStorePreEventListener;
import org.apache.hadoop.hive.metastore.ServletSecurity.AuthType;
import org.apache.hadoop.hive.metastore.api.MetaException;
import org.apache.hadoop.hive.metastore.conf.MetastoreConf.ConfVars;
import org.apache.hadoop.hive.metastore.events.PreEventContext;
import org.apache.hadoop.hive.ql.security.authorization.plugin.metastore.HiveMetaStoreAuthorizer;
import org.apache.iceberg.CatalogProperties;
import org.apache.iceberg.Schema;
import org.apache.iceberg.catalog.Namespace;
import org.apache.iceberg.catalog.TableIdentifier;
import org.apache.iceberg.hive.IcebergCatalogProperties;
import org.apache.iceberg.rest.RESTCatalog;
import org.apache.iceberg.rest.extension.HiveRESTCatalogServerExtension;
import org.apache.iceberg.types.Types;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.RegisterExtension;

/**
 * Commits through the REST catalog embedded in HMS hold a metastore client while HMS runs its pre-event listeners in
 * the same thread. Authorizing the commit must not need another client of the same pool: as many overlapping commits
 * as the pool has clients would wait for each other forever.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TestRESTCatalogConcurrentCommits {
  private static final String SERVLET_ID_KEY = "metastore.in.test.iceberg.catalog.servlet.id";
  private static final int CONCURRENCY = CatalogProperties.CLIENT_POOL_SIZE_DEFAULT;
  private static final long TIMEOUT_SECONDS = 30;
  private static final Namespace NAMESPACE = Namespace.of("concurrent_commits");
  private static final Schema SCHEMA = new Schema(Types.NestedField.optional(1, "id", Types.IntegerType.get()));

  @RegisterExtension
  private static final HiveRESTCatalogServerExtension REST_CATALOG_EXTENSION =
      HiveRESTCatalogServerExtension.builder(AuthType.SIMPLE)
          .addMetaStoreSchemaClassName(ITestsSchemaInfo.class)
          .configure(ConfVars.PRE_EVENT_LISTENERS.getVarname(),
              OverlapListener.class.getName() + "," + HiveMetaStoreAuthorizer.class.getName())
          // The test server gives the REST catalog a client pool of its own. In production, it shares the pool with the
          // storage handler, as both use the default cache key. Make the storage handler use the same key here, too.
          .configure(
              IcebergCatalogProperties.catalogPropertyConfigKey(
                  IcebergCatalogProperties.ICEBERG_DEFAULT_CATALOG_NAME, CatalogProperties.CLIENT_POOL_CACHE_KEYS),
              "conf:" + SERVLET_ID_KEY)
          .build();

  private RESTCatalog catalog;

  /** Runs before the authorizer and holds alter_table calls until all the concurrent ones have a client. */
  public static class OverlapListener extends MetaStorePreEventListener {
    private static volatile CountDownLatch latch = new CountDownLatch(0);

    public OverlapListener(Configuration config) {
      super(config);
    }

    @Override
    public void onEvent(PreEventContext context) throws MetaException {
      if (context.getEventType() != PreEventContext.PreEventType.ALTER_TABLE) {
        return;
      }
      latch.countDown();
      try {
        if (!latch.await(TIMEOUT_SECONDS / 3, TimeUnit.SECONDS)) {
          throw new MetaException("The commits did not overlap");
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new MetaException("Interrupted");
      }
    }
  }

  @BeforeAll
  void setup() {
    catalog = new RESTCatalog();
    catalog.setConf(new Configuration());
    catalog.initialize("rest", Map.of(
        CatalogProperties.URI, REST_CATALOG_EXTENSION.getRestEndpoint(),
        "header.x-actor-username", "USER_1"));
    catalog.createNamespace(NAMESPACE);
  }

  @AfterAll
  void teardown() throws Exception {
    catalog.close();
  }

  @Test
  void testCommitsToDifferentTables() throws Exception {
    for (int i = 0; i < CONCURRENCY; i++) {
      catalog.createTable(identifier("commit", i), SCHEMA);
    }
    runConcurrently(i ->
        catalog.loadTable(identifier("commit", i)).updateProperties().set("test.key", "value").commit());
    for (int i = 0; i < CONCURRENCY; i++) {
      Assertions.assertEquals("value", catalog.loadTable(identifier("commit", i)).properties().get("test.key"));
    }
  }

  @Test
  void testRenamesOfDifferentTables() throws Exception {
    for (int i = 0; i < CONCURRENCY; i++) {
      catalog.createTable(identifier("rename", i), SCHEMA);
    }
    runConcurrently(i -> catalog.renameTable(identifier("rename", i), identifier("renamed", i)));
    for (int i = 0; i < CONCURRENCY; i++) {
      Assertions.assertTrue(catalog.tableExists(identifier("renamed", i)));
    }
  }

  @Test
  void testCommitsToDifferentViews() throws Exception {
    for (int i = 0; i < CONCURRENCY; i++) {
      catalog.buildView(identifier("view", i)).withQuery("hive", "SELECT 1 AS id").withSchema(SCHEMA)
          .withDefaultNamespace(NAMESPACE).create();
    }
    runConcurrently(i ->
        catalog.loadView(identifier("view", i)).updateProperties().set("test.key", "value").commit());
    for (int i = 0; i < CONCURRENCY; i++) {
      Assertions.assertEquals("value", catalog.loadView(identifier("view", i)).properties().get("test.key"));
    }
  }

  private static TableIdentifier identifier(String prefix, int index) {
    return TableIdentifier.of(NAMESPACE, prefix + "_" + index);
  }

  private static void runConcurrently(IntConsumer action) throws Exception {
    OverlapListener.latch = new CountDownLatch(CONCURRENCY);
    ExecutorService executor = Executors.newFixedThreadPool(CONCURRENCY);
    try {
      List<Future<?>> futures = new ArrayList<>();
      for (int i = 0; i < CONCURRENCY; i++) {
        final int index = i;
        futures.add(executor.submit(() -> action.accept(index)));
      }
      for (Future<?> future : futures) {
        try {
          future.get(TIMEOUT_SECONDS, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
          Assertions.fail("The commits are stuck. Threads waiting for a metastore client:\n" + clientPoolWaiters());
        }
      }
    } finally {
      executor.shutdownNow();
    }
  }

  private static String clientPoolWaiters() {
    return Thread.getAllStackTraces().entrySet().stream()
        .filter(entry -> Arrays.stream(entry.getValue()).anyMatch(frame ->
            frame.getClassName().equals("org.apache.iceberg.ClientPoolImpl") && frame.getMethodName().equals("get")))
        .map(entry -> entry.getKey().getName() + "\n    " +
            Arrays.stream(entry.getValue()).map(StackTraceElement::toString).collect(Collectors.joining("\n    ")))
        .collect(Collectors.joining("\n"));
  }
}
