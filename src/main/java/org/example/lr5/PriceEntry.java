package org.example.lr5;

//хранит данные одного товара
public record PriceEntry(String articul, String name, double price, double weight) {
    public PriceEntry {
        if (articul == null || articul.isBlank() || name == null || name.isBlank()
                || !Double.isFinite(price) || price < 0
                || !Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Invalid price entry");
        }
    }
}
