package org.example.lr123;


public interface StorageRule {
    String name();
    boolean canStore(Product product);
}
