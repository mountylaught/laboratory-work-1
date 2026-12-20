package org.example.lr5;

import org.example.lr1.Product;

public interface ProductStore {
    Product find(String articul);
    void save(Product product);
}
