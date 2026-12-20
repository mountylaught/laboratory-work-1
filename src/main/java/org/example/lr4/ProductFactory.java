package org.example.lr4;

import org.example.lr123.Product;

public interface ProductFactory {

    Product create(String category, ProductSpec spec);

}