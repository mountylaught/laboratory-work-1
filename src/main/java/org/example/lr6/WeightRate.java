package org.example.lr6;

public class WeightRate implements StorageRate {
    public double cost(double volume, double weight, int days) { return weight * days * 2; }
}
