package org.example.lr7;

public class StockBoard implements StockListener {
    private String display = "";
    public void onChange(StockChanged event) {
        display = event.articul() + ": " + event.quantity();
    }
    public String display() { return display; }
}
