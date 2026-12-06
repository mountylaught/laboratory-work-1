package org.example;

public interface ProductFactory {

    Product create(String category, ProductSpec spec);

}