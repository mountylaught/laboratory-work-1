package org.example.lr6;

import java.util.ArrayList;
import java.util.List;

public class StockHistory {
    private final List<StockCommand> history = new ArrayList<>();
    public void execute(StockCommand command) {
        command.execute();
        history.add(command);
    }
    public void undo() {
        if (history.isEmpty()) throw new IllegalStateException();
        history.get(history.size() - 1).undo();
        history.remove(history.size() - 1);
    }
}
