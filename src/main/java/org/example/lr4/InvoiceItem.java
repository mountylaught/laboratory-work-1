
package org.example.lr4;

public record InvoiceItem(
        String articul,
        String name,
        int quantity,
        double unitPrice
) {

    public InvoiceItem {

        if (articul == null || articul.isBlank()) {
            throw new IllegalArgumentException("Артикул не может быть пустым");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название товара не может быть пустым");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше нуля");
        }

        if (!Double.isFinite(unitPrice) || unitPrice <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
    }

    public double totalPrice() {
        return quantity * unitPrice;
    }
}
