package org.example.lr6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StockHistoryTest {
    @Test void составная_команда_отменяется_в_обратном_порядке() {
        Stock stock = new Stock(10);
        CompositeStockCommand command = new CompositeStockCommand();
        command.add(new ReceiptCommand(stock, 5));
        command.add(new ShipmentCommand(stock, 3));
        command.execute();
        assertEquals(12, stock.quantity());
        command.undo();
        assertEquals(10, stock.quantity());
    }

    @Test void составная_команда_отменяет_выполненное_при_сбое() {
        Stock stock = new Stock(10);
        CompositeStockCommand command = new CompositeStockCommand();
        command.add(new ReceiptCommand(stock, 1));
        command.add(new ShipmentCommand(stock, 20));
        assertThrows(IllegalArgumentException.class, command::execute);
        assertEquals(10, stock.quantity());
    }
    @Test void отменяет_приход_отгрузку_и_корректировку() {
        Stock stock = new Stock(10);
        StockHistory history = new StockHistory();
        history.execute(new ReceiptCommand(stock, 5));
        history.execute(new ShipmentCommand(stock, 3));
        history.execute(new AdjustmentCommand(stock, -2));
        assertEquals(10, stock.quantity());
        history.undo();
        history.undo();
        history.undo();
        assertEquals(10, stock.quantity());
    }

    @Test void выполняет_и_отменяет_команды() {
        Stock stock = new Stock(10);
        StockHistory history = new StockHistory();
        history.execute(new ChangeStock(stock, 5));
        history.execute(new ChangeStock(stock, -3));
        assertEquals(12, stock.quantity());
        history.undo();
        assertEquals(15, stock.quantity());
        history.undo();
        assertEquals(10, stock.quantity());
    }
    @Test void отклоняет_отрицательный_остаток() {
        Stock stock = new Stock(2);
        assertThrows(IllegalArgumentException.class, () -> new ChangeStock(stock, -3).execute());
        assertEquals(2, stock.quantity());
    }
}
