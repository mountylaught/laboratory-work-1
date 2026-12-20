
package org.example.lr4;

import org.example.lr123.FrozenProduct;

import org.example.lr123.BulkProduct;
import org.example.lr123.FragileProduct;
import org.example.lr123.PerishableProduct;
import org.example.lr123.Product;
import org.example.lr123.Perishable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class DefaultProductFactory implements ProductFactory {

    private final Map<String, Function<ProductSpec, Product>> registry = new HashMap<>();

    public DefaultProductFactory() {

        register("perishable", spec ->
                new PerishableProduct(
                        spec.articul(),
                        spec.name(),
                        spec.price(),
                        spec.quantity(),
                        spec.minStock(),
                        spec.weight(),
                        spec.volume(),
                        (int) spec.extra()
                )
        );

        register("fragile", spec ->
                new FragileProduct(
                        spec.articul(),
                        spec.name(),
                        spec.price(),
                        spec.quantity(),
                        spec.minStock(),
                        spec.weight(),
                        spec.volume(),
                        spec.extra()
                )
        );

        register("bulk", spec ->
                new BulkProduct(
                        spec.articul(),
                        spec.name(),
                        spec.price(),
                        spec.quantity(),
                        spec.minStock(),
                        spec.volume()
                )
        );

        // Дополнительная разновидность товара
        register("frozen", spec ->
                new FrozenProduct(
                        spec.articul(),
                        spec.name(),
                        spec.price(),
                        spec.quantity(),
                        spec.minStock(),
                        spec.weight(),
                        spec.volume()
                )
        );
    }

    public void register(
            String category,
            Function<ProductSpec, Product> creator
    ) {

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                    "Категория не может быть пустой"
            );
        }

        if (creator == null) {
            throw new IllegalArgumentException(
                    "Создатель товара не может быть null"
            );
        }

        registry.put(category, creator);
    }

    @Override
    public Product create(String category, ProductSpec spec) {

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                    "Категория не может быть пустой"
            );
        }

        if (spec == null) {
            throw new IllegalArgumentException(
                    "Описание товара не может быть null"
            );
        }

        Function<ProductSpec, Product> creator = registry.get(category);

        if (creator == null) {
            throw new IllegalArgumentException(
                    "Неизвестная категория товара: " + category
            );
        }

        return creator.apply(spec);
    }
}
