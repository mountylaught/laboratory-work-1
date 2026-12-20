package org.example.lr6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryTest {
    @Test void оприходует_только_принятую_поставку() {
        Delivery delivery = new Delivery();
        delivery.advance();
        delivery.advance();
        delivery.accept();
        delivery.post();
        assertTrue(delivery.received());
    }
    @Test void запрещает_оприходование_заявки() {
        assertThrows(IllegalStateException.class, () -> new Delivery().post());
    }
    @Test void не_проводит_отклонённую_поставку() {
        Delivery delivery = new Delivery();
        delivery.advance();
        delivery.advance();
        delivery.reject();
        assertThrows(IllegalStateException.class, delivery::advance);
    }
}
