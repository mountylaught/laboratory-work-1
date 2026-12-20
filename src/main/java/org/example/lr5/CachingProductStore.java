package org.example.lr5;

import org.example.lr123.Product;

import java.util.HashMap;
import java.util.Map;

public class CachingProductStore implements ProductStore {
    private final ProductStore inner;
    private final Map<String, Product> cache = new HashMap<>();

    public CachingProductStore(ProductStore inner) {
        this.inner = inner;
    }

    public Product find(String articul) {
        Product product = cache.get(articul);
        if (product == null) {
            product = inner.find(articul);
            if (product != null) {
                cache.put(articul, product);
            }
        }
        return product;
    }

    public void save(Product product) {
        inner.save(product);
        cache.remove(product.getArticul());
    }
}
