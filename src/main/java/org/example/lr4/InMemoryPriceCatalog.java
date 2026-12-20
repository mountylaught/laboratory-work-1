package org.example.lr4;

import java.util.HashMap;
import java.util.Map;

public class InMemoryPriceCatalog implements PriceCatalog {

    private final Map<String, Double> prices = new HashMap<>();

    public void put(String articul, double price) {
        prices.put(articul, price);
    }

    @Override
    public double getPrice(String articul) {
        Double price = prices.get(articul);

        if (price == null) {
            throw new IllegalArgumentException(
                    "Товар не найден: " + articul
            );
        }

        return price;
    }
}
