package org.example.lr3;

import org.example.lr2.BulkProduct;
import org.example.lr2.FragileProduct;
import org.example.lr2.PerishableProduct;
import org.example.lr2.Product;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StorageCostTest {

    @Test
    void скоропортящийся_товар_платит_надбавку_за_охлаждение() {
        // база 0.5 × 1.0 × 100 × 30 = 1500; надбавка 30 % = 450
        Product milk = new PerishableProduct("ml-001", "Молоко", 80, 100, 20, 1.0, 1.0, 7);

        assertEquals(1950.0, milk.storageCost(30), 1e-9);
    }

    @Test
    void хрупкий_товар_платит_надбавку_за_упаковку() {
        // база 0.5 × 10 × 5 × 30 = 750; упаковка 150 × 5 = 750
        Product vase = new FragileProduct("vs-001", "Ваза", 3000, 5, 1, 2.0, 10.0, 150);

        assertEquals(1500.0, vase.storageCost(30), 1e-9);
    }

    @Test
    void весовой_товар_платит_надбавку_за_килограммы() {
        // база 0.5 × 1.5 × 200 × 30 = 4500; надбавка 0.1 × 200 = 20
        Product rice = new BulkProduct("rc-001", "Рис", 90, 200, 50, 1.5);

        assertEquals(4520.0, rice.storageCost(30), 1e-9);
    }
}
