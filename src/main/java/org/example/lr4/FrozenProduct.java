package org.example.lr4;

import org.example.lr1.Product;

public class FrozenProduct extends Product {
    private static final double MAX_TEMPERATURE = -18.0;
    private static final double FREEZE_RATE = 0.5;

    public FrozenProduct(String articul, String name, double price, int quantity, int minStock,
                         double weight, double volume) {
        super(articul, name, price, quantity, minStock, weight, volume, false);
    }

    @Override
    protected double surcharge(double baseCost, int days) { return baseCost * FREEZE_RATE; }   // заморозка

    @Override
    public double maxStorageTemperature() { return MAX_TEMPERATURE; }
}

