package org.example.lr2;

public class NonPerishable implements Perishability {
    @Override
    public double surcharge(double baseCost) {
        return 0;
    }

    @Override
    public boolean isExpired(int daysStorage) {
        return false;
    }

}
