package org.example.lr7;

import java.util.HashMap;
import java.util.Map;

public class WarehouseStock {
    private final EventBus bus;
    private final StockPublisher publisher;
    private final Map<String, Integer> quantities = new HashMap<>();

    public WarehouseStock(EventBus bus) {
        this(bus, new StockPublisher());
    }

    public WarehouseStock(EventBus bus, StockPublisher publisher) {
        this.bus = bus;
        this.publisher = publisher;
    }

    public void change(String articul, int quantity) {
        if (articul == null || articul.isBlank() || quantity < 0) {
            throw new IllegalArgumentException();
        }
        quantities.put(articul, quantity);
        StockChanged event = new StockChanged(articul, quantity);
        publisher.publish(event);
        bus.publish(event);
    }

    public int quantity(String articul) {
        return quantities.getOrDefault(articul, 0);
    }
}