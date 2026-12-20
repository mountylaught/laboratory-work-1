package org.example.lr6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryReportTest {
    @Test void формирует_акт_через_стратегию() {
        InventoryWithStrategy inventory = new InventoryWithStrategy(new ExternalAct());
        assertEquals("8;-2", inventory.createAct(new Stock(10), 8));
    }

    @Test void меняет_формат_акта() {
        assertEquals("8;2", new InventoryReport(new ExternalAct()).build(8, 6));
        assertEquals("Counted: 8, difference: 2", new InventoryReport(new TextAct()).build(8, 6));
    }
}
