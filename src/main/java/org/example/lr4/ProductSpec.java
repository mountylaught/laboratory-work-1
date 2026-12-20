package org.example.lr4;

public record ProductSpec(
        String articul,
        String name,
        double price,
        int quantity,
        int minStock,
        double weight,
        double volume,
        double extra
) {
}