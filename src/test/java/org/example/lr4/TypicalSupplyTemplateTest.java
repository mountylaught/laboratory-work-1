
package org.example.lr4;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TypicalSupplyTemplateTest {

    @Test
    void shouldCopyTemplateAndChangeQuantities() {
        TypicalSupplyTemplate template = new TypicalSupplyTemplate(
                "ООО Поставщик",
                List.of(
                        new InvoiceItem("p-001", "Ваза", 5, 3000),
                        new InvoiceItem("p-002", "Тарелка", 10, 500)
                ),
                LocalDate.of(2026, 12, 13),
                "Оплата в течение 10 дней",
                5
        );

        TypicalSupplyTemplate copy =
                template.copyWithQuantities(List.of(20, 30));

        assertEquals(20, copy.getItems().get(0).quantity());
        assertEquals(30, copy.getItems().get(1).quantity());

        assertEquals(5, template.getItems().get(0).quantity());
        assertEquals(10, template.getItems().get(1).quantity());
    }

    @Test
    void shouldPreserveOtherTemplateData() {
        TypicalSupplyTemplate template = new TypicalSupplyTemplate(
                "ООО Поставщик",
                List.of(new InvoiceItem("p-001", "Ваза", 5, 3000)),
                LocalDate.of(2026, 12, 13),
                "Предоплата",
                10
        );

        TypicalSupplyTemplate copy =
                template.copyWithQuantities(List.of(15));

        assertEquals(template.getSupplier(), copy.getSupplier());
        assertEquals(template.getDate(), copy.getDate());
        assertEquals(template.getPaymentTerms(), copy.getPaymentTerms());
        assertEquals(template.getDiscountPercent(), copy.getDiscountPercent());
    }

    @Test
    void shouldRejectDifferentNumberOfQuantities() {
        TypicalSupplyTemplate template = new TypicalSupplyTemplate(
                "ООО Поставщик",
                List.of(
                        new InvoiceItem("p-001", "Ваза", 5, 3000),
                        new InvoiceItem("p-002", "Тарелка", 10, 500)
                ),
                LocalDate.of(2026, 12, 13),
                "Предоплата",
                0
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> template.copyWithQuantities(List.of(20))
        );
    }
}
