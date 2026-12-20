package org.example.lr2;

import org.example.lr1.Product;

public interface StorageRule {
    String name();
    boolean canStore(Product product);
}
