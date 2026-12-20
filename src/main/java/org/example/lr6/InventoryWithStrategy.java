package org.example.lr6;

public class InventoryWithStrategy {
    private final ActFormat format;

    public InventoryWithStrategy(ActFormat format) {
        this.format = format;
    }

    public String createAct(Stock stock, int counted) {
        if (counted < 0) throw new IllegalArgumentException();
        int difference = counted - stock.quantity();
        return format.format(counted, difference);
    }
}
