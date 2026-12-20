package org.example.lr6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryProcessTest {
    @Test void проводит_полную_и_выборочную_инвентаризацию() {
        Stock stock = new Stock(10);
        assertEquals("Full: 10, difference: 0", new FullInventory(stock).run());
        assertEquals("Sample: 8, difference: -2", new SampleInventory(stock, 8).run());
    }
}
