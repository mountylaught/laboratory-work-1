package org.example.lr5;

public record StockItem(String articul, double price, int quantity) implements StockNode {
    public StockItem {
        if (articul == null || articul.isBlank() || !Double.isFinite(price)
                || price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Invalid stock item");
        }
    }

    public double total() {
        return price * quantity;
    }
}
