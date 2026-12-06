package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class DefaultProductFactory implements ProductFactory {

    private final Map<String, Function<ProductSpec, Product>> registry = new HashMap<>();

    public void register(String category, Function<ProductSpec, Product> creator) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Категория не может быть пустой");
        }

        if (creator == null) {
            throw new IllegalArgumentException("Создатель товара не может быть null");
        }

        registry.put(category, creator);
    }

    @Override
    public Product create(String category, ProductSpec spec) {
        Function<ProductSpec, Product> creator = registry.get(category);

        if (creator == null) {
            throw new IllegalArgumentException("Неизвестная категория товара: " + category);
        }

        return creator.apply(spec);
    }
}