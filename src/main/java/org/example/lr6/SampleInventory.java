package org.example.lr6;

public class SampleInventory extends InventoryProcess {
    private final Stock stock;
    private final int sample;
    private int difference;
    public SampleInventory(Stock stock, int sample) { this.stock = stock; this.sample = sample; }
    protected void prepare() {
        if (sample < 0) throw new IllegalArgumentException();
    }
    protected void count() {}
    protected void compare() { difference = sample - stock.quantity(); }
    protected String act() { return "Sample: " + sample + ", difference: " + difference; }
}
