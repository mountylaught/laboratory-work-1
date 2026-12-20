package org.example.lr7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EventBusTest {
    @Test void обновляет_табло_через_шину() {
        EventBus bus = new EventBus();
        StockBoard board = new StockBoard();
        bus.subscribe(StockChanged.class, board::onChange);
        new WarehouseStock(bus).change("A", 7);
        assertEquals("A: 7", board.display());
    }
    @Test void доставляет_события_нужного_типа() {
        EventBus bus = new EventBus();
        MovementLog log = new MovementLog();
        bus.subscribe(StockChanged.class, log::onChange);
        bus.publish("other");
        assertEquals(0, log.count());
        bus.publish(new StockChanged("A", 2));
        assertEquals(1, log.count());
    }
}
