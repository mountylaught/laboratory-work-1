
package org.example.lr4;

import org.example.lr123.FragileProduct;
import org.example.lr123.Product;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class IncomingInvoiceTest {

    @Test
    void shouldBuildCorrectInvoice() {

        Product product = new FragileProduct(
                "vs-001",
                "Ваза",
                3000,
                10,
                1,
                2.0,
                10.0,
                150
        );

        IncomingInvoice invoice = new IncomingInvoice.Builder()
                .supplier("ООО Поставщик")
                .addItem(product, 5)
                .date(LocalDate.of(2026, 12, 13))
                .paymentTerms("Отсрочка 30 дней")
                .discountPercent(10)
                .build();

        assertEquals("ООО Поставщик", invoice.getSupplier());
        assertEquals(1, invoice.getItems().size());
        assertEquals(10, invoice.getDiscountPercent());
        assertEquals(13_500, invoice.totalPrice(), 0.001);
    }

    @Test
    void shouldRejectInvoiceWithoutSupplier() {

        IncomingInvoice.Builder builder = new IncomingInvoice.Builder()
                .addItem(
                        new FragileProduct(
                                "vs-001",
                                "Ваза",
                                3000,
                                10,
                                1,
                                2.0,
                                10.0,
                                150
                        ),
                        5
                )
                .date(LocalDate.now())
                .paymentTerms("Предоплата");

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void shouldRejectInvoiceWithoutItems() {

        IncomingInvoice.Builder builder = new IncomingInvoice.Builder()
                .supplier("ООО Поставщик")
                .date(LocalDate.now())
                .paymentTerms("Предоплата");

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void shouldRejectInvalidDiscount() {

        IncomingInvoice.Builder builder = new IncomingInvoice.Builder()
                .supplier("ООО Поставщик")
                .addItem(
                        new FragileProduct(
                                "vs-001",
                                "Ваза",
                                3000,
                                10,
                                1,
                                2.0,
                                10.0,
                                150
                        ),
                        5
                )
                .date(LocalDate.now())
                .paymentTerms("Предоплата")
                .discountPercent(150);

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void shouldKeepInvoiceIndependentFromProductChanges() {

        Product product = new FragileProduct(
                "vs-001",
                "Ваза",
                3000,
                10,
                1,
                2.0,
                10.0,
                150
        );

        IncomingInvoice invoice = new IncomingInvoice.Builder()
                .supplier("ООО Поставщик")
                .addItem(product, 5)
                .date(LocalDate.now())
                .paymentTerms("Предоплата")
                .build();

        product.ship(5);

        assertEquals(5, invoice.getItems().get(0).quantity());
    }
}
