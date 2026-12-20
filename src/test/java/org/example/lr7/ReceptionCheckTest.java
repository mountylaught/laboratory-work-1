package org.example.lr7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReceptionCheckTest {
    private ReceptionCheck chain() {
        return new SupplierCheck(new InvoiceCheck(new DateCheck(new SpaceCheck(new AcceptCheck()))));
    }
    @Test void принимает_корректную_заявку() {
        assertTrue(chain().check(new ReceptionRequest(true, true, true, true)).accepted());
    }
    @Test void останавливает_цепочку_при_каждом_отказе() {
        assertEquals("Поставщик не подтверждён", chain().check(new ReceptionRequest(false, true, true, true)).reason());
        assertEquals("Неверная накладная", chain().check(new ReceptionRequest(true, false, true, true)).reason());
        assertEquals("Истёк срок годности", chain().check(new ReceptionRequest(true, true, false, true)).reason());
        assertEquals("Недостаточно места", chain().check(new ReceptionRequest(true, true, true, false)).reason());
    }
}
