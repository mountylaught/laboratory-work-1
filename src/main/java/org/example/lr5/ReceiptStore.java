package org.example.lr5;

import java.util.HashMap;
import java.util.Map;

public class ReceiptStore {
    private final Map<String, Integer> quantities = new HashMap<>();

    public void receive(Delivery delivery) {
        quantities.merge(delivery.articul(), delivery.quantity(), Integer::sum);
    }

    public void cancel(Delivery delivery) {
        quantities.compute(delivery.articul(), (key, value) -> value - delivery.quantity());
    }

    public int total() {
        return quantities.values().stream().mapToInt(Integer::intValue).sum();
    }
}
