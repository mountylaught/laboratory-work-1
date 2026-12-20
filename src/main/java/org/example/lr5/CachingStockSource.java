package org.example.lr5;

public class CachingStockSource implements StockSource {
    private final StockSource source;
    private final TtlCache<String, Integer> cache;

    public CachingStockSource(StockSource source, TtlCache<String, Integer> cache) {
        this.source = source;
        this.cache = cache;
    }

    public int quantity(String articul) {
        Integer value = cache.get(articul);
        if (value == null) {
            value = source.quantity(articul);
            cache.put(articul, value);
        }
        return value;
    }

    public void invalidate(String articul) {
        cache.invalidate(articul);
    }
}
