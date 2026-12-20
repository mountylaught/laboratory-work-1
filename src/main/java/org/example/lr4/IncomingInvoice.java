
package org.example.lr4;

import org.example.lr123.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class IncomingInvoice {

    private final String supplier;
    private final List<InvoiceItem> items;
    private final LocalDate date;
    private final String paymentTerms;
    private final double discountPercent;

    private IncomingInvoice(Builder builder) {

        this.supplier = builder.supplier;
        this.items = List.copyOf(builder.items);
        this.date = builder.date;
        this.paymentTerms = builder.paymentTerms;
        this.discountPercent = builder.discountPercent;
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

    public double totalPrice() {

        double total = 0;

        for (InvoiceItem item : items) {
            total += item.totalPrice();
        }

        return total * (1 - discountPercent / 100);
    }

    public static class Builder {

        private String supplier;
        private final List<InvoiceItem> items = new ArrayList<>();
        private LocalDate date;
        private String paymentTerms;
        private double discountPercent = 0;

        public Builder supplier(String supplier) {
            this.supplier = supplier;
            return this;
        }

        public Builder addItem(Product product, int quantity) {

            if (product == null) {
                throw new IllegalArgumentException("Товар не может быть null");
            }

            items.add(new InvoiceItem(
                    product.getArticul(),
                    product.getName(),
                    quantity,
                    product.getPrice()
            ));

            return this;
        }

        public Builder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder paymentTerms(String paymentTerms) {
            this.paymentTerms = paymentTerms;
            return this;
        }

        public Builder discountPercent(double discountPercent) {
            this.discountPercent = discountPercent;
            return this;
        }

        public IncomingInvoice build() {

            if (supplier == null || supplier.isBlank()) {
                throw new IllegalStateException("Не указан поставщик");
            }

            if (items.isEmpty()) {
                throw new IllegalStateException("Накладная должна содержать товары");
            }

            if (date == null) {
                throw new IllegalStateException("Не указана дата поставки");
            }

            if (paymentTerms == null || paymentTerms.isBlank()) {
                throw new IllegalStateException("Не указаны условия оплаты");
            }

            if (!Double.isFinite(discountPercent)
                    || discountPercent < 0
                    || discountPercent > 100) {
                throw new IllegalStateException("Скидка должна быть от 0 до 100%");
            }

            return new IncomingInvoice(this);
        }
    }
}
