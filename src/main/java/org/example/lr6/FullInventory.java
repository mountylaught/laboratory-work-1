package org.example.lr6;

public class FullInventory extends InventoryProcess {
    private final Stock stock;
    private int counted;
    private int difference;
    public FullInventory(Stock stock) { this.stock = stock; }
    protected void prepare() { counted = 0; difference = 0; }
    protected void count() { counted = stock.quantity(); }
    protected void compare() { difference = counted - stock.quantity(); }
    protected String act() { return "Full: " + counted + ", difference: " + difference; }
}
