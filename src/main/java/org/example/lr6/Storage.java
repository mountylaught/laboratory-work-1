package org.example.lr6;

public class Storage {
    private StorageRate rate;
    public Storage(StorageRate rate) { this.rate = rate; }
    public void setRate(StorageRate rate) { this.rate = rate; }
    public double cost(double volume, double weight, int days) {
        if (volume < 0 || weight < 0 || days < 0) throw new IllegalArgumentException();
        return rate.cost(volume, weight, days);
    }
}
