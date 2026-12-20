package org.example.lr5;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {
    @Test
    void загружает_карточку_при_первом_обращении() {
        AtomicInteger calls = new AtomicInteger();
        ProductCard card = new LazyProductCard("A", id -> {
            calls.incrementAndGet();
            return new CardData("Tea", List.of("tea.jpg"));
        });
        assertEquals("A", card.articul());
        assertEquals(0, calls.get());
        assertEquals("Tea", card.description());
        assertEquals(List.of("tea.jpg"), card.images());
        assertEquals(1, calls.get());
    }

    @Test
    void обновляет_остаток_после_истечения_и_сброса() {
        AtomicLong time = new AtomicLong();
        AtomicInteger calls = new AtomicInteger();
        CachingStockSource source = new CachingStockSource(
                id -> calls.incrementAndGet(), new TtlCache<>(100, 2, time::get));
        assertEquals(1, source.quantity("A"));
        time.set(99);
        assertEquals(1, source.quantity("A"));
        time.set(100);
        assertEquals(2, source.quantity("A"));
        source.invalidate("A");
        assertEquals(3, source.quantity("A"));
    }

    @Test
    void ограничивает_размер_кеша() {
        AtomicInteger calls = new AtomicInteger();
        CachingStockSource source = new CachingStockSource(
                id -> calls.incrementAndGet(), new TtlCache<>(100, 2, () -> 0L));
        source.quantity("A");
        source.quantity("B");
        source.quantity("C");
        source.quantity("A");
        assertEquals(4, calls.get());
    }

    @Test
    void измеряет_число_обращений_к_источнику() {
        AtomicLong time = new AtomicLong();
        AtomicInteger calls = new AtomicInteger();
        StockSource direct = id -> {
            calls.incrementAndGet();
            return 10;
        };
        for (int i = 0; i < 100; i++) {
            direct.quantity("A" + i % 5);
        }
        assertEquals(100, calls.get());
        calls.set(0);
        StockSource cached = new CachingStockSource(direct, new TtlCache<>(100, 10, time::get));
        for (int i = 0; i < 100; i++) {
            cached.quantity("A" + i % 5);
        }
        assertEquals(5, calls.get());
        time.set(100);
        for (int i = 0; i < 100; i++) {
            cached.quantity("A" + i % 5);
        }
        assertEquals(10, calls.get());
    }
}
