package org.example.lr7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {
    @Test void изменение_склада_уведомляет_подписчика() {
        StockPublisher publisher = new StockPublisher();
        MovementLog log = new MovementLog();
        publisher.subscribe(log);
        WarehouseStock stock = new WarehouseStock(new EventBus(), publisher);
        stock.change("A", 4);
        assertEquals(4, stock.quantity("A"));
        assertEquals(1, log.count());
    }
    @Test void доставляет_событие_и_отписывает_наблюдателя() {
        StockPublisher publisher = new StockPublisher();
        MovementLog log = new MovementLog();
        MinimumMonitor monitor = new MinimumMonitor(5);
        BuyerNotice buyer = new BuyerNotice(5);
        publisher.subscribe(log);
        publisher.subscribe(monitor);
        publisher.subscribe(buyer);
        publisher.publish(new StockChanged("A", 3));
        assertEquals(1, log.count());
        assertTrue(monitor.low());
        assertEquals(1, buyer.count());
        publisher.unsubscribe(log);
        publisher.publish(new StockChanged("A", 8));
        assertEquals(1, log.count());
        assertFalse(monitor.low());
    }
    @Test void продолжает_рассылку_при_ошибке_и_отписке() {
        StockPublisher publisher = new StockPublisher();
        MovementLog log = new MovementLog();
        publisher.subscribe(e -> { throw new IllegalStateException(); });
        publisher.subscribe(e -> publisher.unsubscribe(log));
        publisher.subscribe(log);
        publisher.publish(new StockChanged("A", 1));
        assertEquals(1, publisher.errors().size());
        assertEquals(1, log.count());
    }
}
