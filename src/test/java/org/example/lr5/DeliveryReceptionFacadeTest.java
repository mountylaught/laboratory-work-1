package org.example.lr5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryReceptionFacadeTest {
    private final ReceiptStore store = new ReceiptStore();

    private DeliveryReceptionFacade facade(DeliveryNotifier notifier) {
        return new DeliveryReceptionFacade(new DeliveryValidator(), store,
                new StockCalculator(store), notifier);
    }

    @Test
    void принимает_поставку() {
        int total = facade(d -> {}).receiveDelivery(new Delivery("A", 4));
        assertEquals(4, total);
        assertEquals(4, store.total());
    }

    @Test
    void отклоняет_неверную_поставку() {
        assertThrows(IllegalArgumentException.class,
                () -> facade(d -> {}).receiveDelivery(new Delivery("A", 0)));
        assertEquals(0, store.total());
    }

    @Test
    void отменяет_только_неудачную_поставку() {
        store.receive(new Delivery("A", 5));
        DeliveryReceptionFacade failing = facade(d -> { throw new IllegalStateException(); });
        assertThrows(IllegalStateException.class,
                () -> failing.receiveDelivery(new Delivery("A", 3)));
        assertEquals(5, store.total());
    }
}
