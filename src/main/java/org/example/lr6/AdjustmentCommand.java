package org.example.lr6;

public class AdjustmentCommand extends ChangeStock {
    public AdjustmentCommand(Stock stock, int difference) {
        super(stock, difference);
    }
}
