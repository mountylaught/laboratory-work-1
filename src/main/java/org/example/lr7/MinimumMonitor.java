package org.example.lr7;

public class MinimumMonitor implements StockListener {
    private final int minimum;
    private boolean low;
    public MinimumMonitor(int minimum) { this.minimum = minimum; }
    public void onChange(StockChanged event) { low = event.quantity() < minimum; }
    public boolean low() { return low; }
}
