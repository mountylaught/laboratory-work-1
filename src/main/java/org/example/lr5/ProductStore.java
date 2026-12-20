package org.example.lr5;

import org.example.lr123.Product;

public interface ProductStore {
    Product find(String articul);
    void save(Product product);
}
