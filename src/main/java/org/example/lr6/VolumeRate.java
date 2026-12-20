package org.example.lr6;

public class VolumeRate implements StorageRate {
    public double cost(double volume, double weight, int days) { return volume * days * 20; }
}
