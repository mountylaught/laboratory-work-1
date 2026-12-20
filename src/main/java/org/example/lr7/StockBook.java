package org.example.lr7;

import java.util.HashMap;
import java.util.Map;

public class StockBook {
    private Map<String, Integer> quantities = new HashMap<>();

    public void set(String articul, int quantity) {
        if (quantity < 0) throw new IllegalArgumentException();
        quantities.put(articul, quantity);
    }
    public int get(String articul) { return quantities.getOrDefault(articul, 0); }

    public static class Snapshot {
        private final Map<String, Integer> values;
        private Snapshot(Map<String, Integer> values) { this.values = new HashMap<>(values); }
    }

    public Snapshot save() { return new Snapshot(quantities); }
    public void restore(Snapshot snapshot) { quantities = new HashMap<>(snapshot.values); }
}
