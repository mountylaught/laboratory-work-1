package org.example.lr2;

import org.example.lr2.Product;

public class PerishableProduct extends Product {
    private static final double COLD_RATE = 0.30;
    private static final double MAX_TEMPERATURE = 6.0;
    private final int lifeDays;

    public PerishableProduct(String articul, String name, double price, int quantity, int minStock, double weight, double volume, int lifeDays) {
        super(articul, name, price, quantity, minStock, weight, volume, false);
        if(lifeDays <= 0) {
            throw new IllegalArgumentException("Количество дней жизни не может быть отрицательным или равно нулю");
        }
        this.lifeDays = lifeDays;
    }

    public boolean isExpired (int daysStored) {
        if (daysStored < 0) {
            throw new IllegalArgumentException("Число суток хранения не может быть отрицательным");
        }
        return daysStored > lifeDays;
    }

    @Override
    protected double surcharge(double baseCost, int days) {
        return baseCost * COLD_RATE;
    }

    @Override
    public double maxStorageTemperature() {
        return MAX_TEMPERATURE;
    }

}
