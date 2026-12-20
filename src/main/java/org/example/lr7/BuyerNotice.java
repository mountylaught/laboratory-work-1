package org.example.lr7;

public class BuyerNotice implements StockListener {
    private final int minimum;
    private int notices;
    public BuyerNotice(int minimum) { this.minimum = minimum; }
    public void onChange(StockChanged event) {
        if (event.quantity() < minimum) notices++;
    }
    public int count() { return notices; }
}
