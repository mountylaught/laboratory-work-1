
package org.example.lr4;

import java.time.LocalDateTime;

public class MovementReport {

    private String articul;
    private String productName;
    private String operation;
    private int quantity;
    private LocalDateTime createdAt;

    public void fill(
            String articul,
            String productName,
            String operation,
            int quantity
    ) {
        if (articul == null || articul.isBlank()) {
            throw new IllegalArgumentException("Артикул не указан");
        }

        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название товара не указано");
        }

        if (operation == null || operation.isBlank()) {
            throw new IllegalArgumentException("Тип операции не указан");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть больше нуля");
        }

        this.articul = articul;
        this.productName = productName;
        this.operation = operation;
        this.quantity = quantity;
        this.createdAt = LocalDateTime.now();
    }

    public void clear() {
        articul = null;
        productName = null;
        operation = null;
        quantity = 0;
        createdAt = null;
    }

    public String getArticul() {
        return articul;
    }

    public String getProductName() {
        return productName;
    }

    public String getOperation() {
        return operation;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
