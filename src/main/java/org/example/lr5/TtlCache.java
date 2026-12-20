package org.example.lr5;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.LongSupplier;

public class TtlCache<K, V> {
    private record Entry<V>(V value, long time) {}

    private final Map<K, Entry<V>> entries = new LinkedHashMap<>();
    private final long ttl;
    private final int limit;
    private final LongSupplier clock;

    public TtlCache(long ttl, int limit, LongSupplier clock) {
        if (ttl <= 0 || limit <= 0) {
            throw new IllegalArgumentException("Invalid cache limits");
        }
        this.ttl = ttl;
        this.limit = limit;
        this.clock = clock;
    }

    public V get(K key) {
        Entry<V> entry = entries.get(key);
        if (entry == null) {
            return null;
        }
        if (clock.getAsLong() - entry.time() >= ttl) {
            entries.remove(key);
            return null;
        }
        return entry.value();
    }

    public void put(K key, V value) {
        entries.remove(key);
        if (entries.size() >= limit) {
            entries.remove(entries.keySet().iterator().next());
        }
        entries.put(key, new Entry<>(value, clock.getAsLong()));
    }

    public void invalidate(K key) {
        entries.remove(key);
    }
}
