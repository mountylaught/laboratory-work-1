package org.example.lr5;

import org.example.lr2.Product;

public interface ProductStore {
    Product find(String articul);
    void save(Product product);
}
