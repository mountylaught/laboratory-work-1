
package org.example.lr4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PriceServiceTest {

    @Test
    void shouldUseInjectedPriceCatalog() {

        PriceCatalog testCatalog = articul -> 100.0;

        PriceService priceService = new PriceService(testCatalog);

        double result = priceService.priceWithVat("test-001");

        assertEquals(122.0, result, 0.001);
    }
}
