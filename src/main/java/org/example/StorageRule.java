package org.example;

public interface StorageRule {
    String name();
    boolean canStore(Product product);
}
