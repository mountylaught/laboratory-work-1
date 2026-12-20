package org.example.lr2;

public class ByKilogram implements Pricing{
    @Override
    public double surcharge(int quantity) {
        return 0.1 * quantity;
    }
}
