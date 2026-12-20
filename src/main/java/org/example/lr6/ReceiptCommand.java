package org.example.lr6;

public class ReceiptCommand extends ChangeStock {
    public ReceiptCommand(Stock stock, int quantity) {
        super(stock, quantity);
        if (quantity <= 0) throw new IllegalArgumentException();
    }
}
