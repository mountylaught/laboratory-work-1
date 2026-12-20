package org.example.lr2;

import org.example.lr2.Product;

public class BulkProduct extends Product{
    private static final double WEIGHING_RATE = 0.1;

    public BulkProduct(String articul, String name, double pricePerKg, int kilograms,
                       int minStock, double volumePerKg) {
        super(articul, name, pricePerKg, kilograms, minStock, 1.0, volumePerKg, false);
    }

    @Override
    protected double surcharge(double baseCost, int days) {
    return WEIGHING_RATE * getQuantity();
    }

    public double getPricePerKg() {
        return getPrice();
    }

}
