package org.example.lr5;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

class SupplierPriceSourceAdapterTest {
    @Test
    void преобразует_цену_и_вес() {
        PriceSource source = new SupplierPriceSourceAdapter(() -> "A1;Tea;12,50;2");
        PriceEntry entry = source.loadPrices().get(0);
        assertEquals(12.5, entry.price(), 0.00001);
        assertEquals(0.90718474, entry.weight(), 0.00001);
    }

    @Test
    void отклоняет_неверную_строку() {
        PriceSource source = new SupplierPriceSourceAdapter(() -> "A1;Tea;bad;2");
        assertThrows(PriceSourceException.class, source::loadPrices);
    }

    @Test
    void сообщает_об_ошибке_источника() {
        PriceSource source = new SupplierPriceSourceAdapter(() -> { throw new IOException(); });
        assertThrows(PriceSourceException.class, source::loadPrices);
    }
}
