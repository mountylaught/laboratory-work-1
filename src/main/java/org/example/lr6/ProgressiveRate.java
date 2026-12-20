package org.example.lr6;

public class ProgressiveRate implements StorageRate {
    public double cost(double volume, double weight, int days) {
        return Math.min(days, 10) * 10 + Math.max(0, days - 10) * 15;
    }
}
