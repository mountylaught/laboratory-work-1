package org.example.lr6;

public class ShipmentCommand extends ChangeStock {
    public ShipmentCommand(Stock stock, int quantity) {
        super(stock, -quantity);
        if (quantity <= 0) throw new IllegalArgumentException();
    }
}
