package org.example.lr123;

public class ByKilogram implements Pricing{
    @Override
    public double surcharge(int quantity) {
        return 0.1 * quantity;
    }
}
