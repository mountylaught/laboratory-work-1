package org.example.lr2;

import org.example.lr2.Product;

public class FragileProduct extends Product {
    private final double packingFee;

    public FragileProduct(String articul, String name, double price, int quantity,
                          int minStock, double weight, double volume, double packingFee) {
        super(articul, name, price, quantity, minStock, weight, volume, true);

        if (packingFee < 0) {
            throw new IllegalArgumentException("Стоимость упаковки за единицу товара не может быть отрицательным");
        }
        this.packingFee = packingFee;
    }

    @Override
    protected double surcharge(double baseCost, int days) {
        return packingFee * getQuantity();
    }
}
