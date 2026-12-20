package org.example.lr6;

import java.util.ArrayList;
import java.util.List;

public class CompositeStockCommand implements StockCommand {
    private final List<StockCommand> commands = new ArrayList<>();
    private int completed;

    public void add(StockCommand command) {
        if (completed != 0) throw new IllegalStateException();
        commands.add(command);
    }

    public void execute() {
        if (completed != 0) throw new IllegalStateException();
        try {
            for (StockCommand command : commands) {
                command.execute();
                completed++;
            }
        } catch (RuntimeException e) {
            if (completed > 0) undo();
            throw e;
        }
    }

    public void undo() {
        if (completed == 0) throw new IllegalStateException();
        while (completed > 0) {
            commands.get(completed - 1).undo();
            completed--;
        }
    }
}
