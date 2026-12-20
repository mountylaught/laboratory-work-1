package org.example.lr6;

public class ChangeStock implements StockCommand {
    private final Stock stock;
    private final int change;
    private int previous;
    private boolean done;
    public ChangeStock(Stock stock, int change) { this.stock = stock; this.change = change; }
    public void execute() {
        if (done) throw new IllegalStateException();
        previous = stock.quantity();
        stock.set(previous + change);
        done = true;
    }
    public void undo() {
        if (!done) throw new IllegalStateException();
        stock.set(previous);
        done = false;
    }
}
