package org.example.lr123;

//скоропортящиеся товары
public class Perishable implements Perishability{
    private final int lifeDays;

    public Perishable(int lifeDays) {
        this.lifeDays = lifeDays;
    }

    @Override
    public double surcharge(double baseCost) {
        return baseCost * 0.3;
    }

    @Override
    public boolean isExpired(int daysStored) {
        return daysStored > lifeDays;
    }



}
