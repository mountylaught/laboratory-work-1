
package org.example.lr4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class TypicalSupplyTemplate {

    private final String supplier;
    private final List<InvoiceItem> items;
    private final LocalDate date;
    private final String paymentTerms;
    private final double discountPercent;

    public TypicalSupplyTemplate(
            String supplier,
            List<InvoiceItem> items,
            LocalDate date,
            String paymentTerms,
            double discountPercent
    ) {
        if (supplier == null || supplier.isBlank()) {
            throw new IllegalArgumentException("Поставщик не указан");
        }

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Поставка должна содержать товары");
        }

        if (date == null) {
            throw new IllegalArgumentException("Дата не указана");
        }

        if (paymentTerms == null || paymentTerms.isBlank()) {
            throw new IllegalArgumentException("Условия оплаты не указаны");
        }

        if (!Double.isFinite(discountPercent)
                || discountPercent < 0
                || discountPercent > 100) {
            throw new IllegalArgumentException("Некорректная скидка");
        }

        this.supplier = supplier;
        this.items = List.copyOf(items);
        this.date = date;
        this.paymentTerms = paymentTerms;
        this.discountPercent = discountPercent;
    }

    public TypicalSupplyTemplate copyWithQuantities(List<Integer> quantities) {
        if (quantities == null || quantities.size() != items.size()) {
            throw new IllegalArgumentException(
                    "Количество новых значений должно совпадать с количеством позиций"
            );
        }

        List<InvoiceItem> copiedItems = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            InvoiceItem item = items.get(i);

            copiedItems.add(new InvoiceItem(
                    item.articul(),
                    item.name(),
                    quantities.get(i),
                    item.unitPrice()
            ));
        }

        return new TypicalSupplyTemplate(
                supplier,
                copiedItems,
                date,
                paymentTerms,
                discountPercent
        );
    }

    public String getSupplier() {
        return supplier;
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getPaymentTerms() {
        return paymentTerms;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }
}
