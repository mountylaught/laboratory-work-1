package org.example.lr5;

public class StockCalculator {
    private final ReceiptStore store;

    public StockCalculator(ReceiptStore store) {
        this.store = store;
    }

    public int calculate() {
        return store.total();
    }
}
