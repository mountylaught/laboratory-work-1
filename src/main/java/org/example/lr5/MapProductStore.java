package org.example.lr5;

import org.example.lr123.Product;

import java.util.HashMap;
import java.util.Map;

//это основное хранилище товаров
public class MapProductStore implements ProductStore {
    private final Map<String, Product> products = new HashMap<>();

    public Product find(String articul) {
        return products.get(articul);
    }

    public void save(Product product) {
        products.put(product.getArticul(), product);
    }
}
