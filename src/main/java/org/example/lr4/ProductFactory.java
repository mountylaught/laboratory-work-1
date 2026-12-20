package org.example.lr4;

import org.example.lr1.Product;

public interface ProductFactory {

    Product create(String category, ProductSpec spec);

}