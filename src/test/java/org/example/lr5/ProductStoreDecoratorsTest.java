package org.example.lr5;

import org.example.lr123.BulkProduct;

import org.example.lr123.Product;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductStoreDecoratorsTest {
    @Test
    void журнал_снаружи_видит_все_чтения() {
        List<String> log = new ArrayList<>();
        ProductStore store = ProductStoreAssembly.create(log);
        store.save(new BulkProduct("A", "Товар", 10, 1, 0, 1));
        log.clear();
        assertEquals(10, store.find("A").getPrice());
        assertEquals(10, store.find("A").getPrice());
        assertEquals(2, log.size());
    }

    @Test
    void журнал_внутри_видит_только_промахи() {
        List<String> log = new ArrayList<>();
        ProductStore store = new CachingProductStore(
                new AuditingProductStore(new MapProductStore(), log));
        store.save(new BulkProduct("A", "Товар", 10, 1, 0, 1));
        log.clear();
        store.find("A");
        store.find("A");
        assertEquals(1, log.size());
    }

    @Test
    void сохранение_сбрасывает_кеш() {
        ProductStore store = new CachingProductStore(new MapProductStore());
        store.save(new BulkProduct("A", "Товар", 10, 1, 0, 1));
        store.find("A");
        store.save(new BulkProduct("A", "Товар", 20, 1, 0, 1));
        assertEquals(20, store.find("A").getPrice());
    }

    @Test
    void повторяет_после_временного_сбоя() {
        ProductStore flaky = new ProductStore() {
            private int calls;
            public Product find(String articul) {
                if (++calls < 3) {
                    throw new TemporaryStoreException("Try again");
                }
                return new BulkProduct(articul, "Товар", 10, 1, 0, 1);
            }
            public void save(Product product) {
                throw new UnsupportedOperationException();
            }
        };
        assertEquals("A", new RetryingProductStore(flaky).find("A").getArticul());
    }
}
