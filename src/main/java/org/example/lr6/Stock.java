package org.example.lr6;

public class Stock {
    private int quantity;
    public Stock(int quantity) { set(quantity); }
    public int quantity() { return quantity; }
    public void set(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException();
        this.quantity = quantity;
    }
}
