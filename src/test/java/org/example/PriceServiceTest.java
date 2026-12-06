package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PriceServiceTest {

    @Test
    void shouldCalculatePriceWithVat() {

        PriceCatalog catalog = articul -> 100.0;

        PriceService service = new PriceService(catalog);

        double result = service.priceWithVat("ml-001");

        double expected = 100.0 * (1 + Product.VAT);

        assertEquals(expected, result, 0.000001);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        PriceCatalog catalog = new InMemoryPriceCatalog();

        PriceService service = new PriceService(catalog);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.priceWithVat("unknown")
        );
    }
}
