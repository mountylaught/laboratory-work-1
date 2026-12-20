package org.example.lr3;

import org.example.lr1.Product;

final class TestProduct {

    private TestProduct() {}

    //Минимальный товар для тестов: надбавка за хранение ровна нулю
    static Product product(String articul, double price, int quantity) {
        return new Product(articul, "Тестовый товар", price, quantity, 0,1.0,1.0,false) {
            @Override
            protected double surcharge(double baseCost, int days) {
                return 0;
            }
        };
    }
}
