package org.example.lr5;

public class DeliveryValidator {
    public void validate(Delivery delivery) {
        if (delivery == null || delivery.articul() == null
                || delivery.articul().isBlank() || delivery.quantity() <= 0) {
            throw new IllegalArgumentException("Invalid delivery");
        }
    }
}
