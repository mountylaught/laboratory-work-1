package org.example;

import java.util.Arrays;

public class Warehouse {
    private Product[] products;
    private int count;

    public Warehouse(int capacity) {
        products = new Product[capacity];
        count = 0;
    }

    public void addProduct(Product p) {
        if (count >= products.length) {
            throw new IllegalStateException("Склад переполнен");
        }
        products[count++] = p;
    }

    public Product findByArticul(String articul) {
        for (int i = 0; i < count; i++) {
            if (products[i].getArticul().equals(articul)) {
                return products[i];
            }
        }
        return null;
    }

    //обнуляет склад, убирает ссылки из массива и ставит count = 0; Это надо, чтобы показать, что закрытие склада не уничтожает карточки товара
    public void close() {
        Arrays.fill(products, 0, count, null);
    }

    //ИНКАПСУЛЯЦИЯ ЭТАЧЕ - это принцип ооп который ограничивает доступ к внутренним состояниям объектам и защищает его данные с учетои правил предметной области
    // Поч  копия???
    public Product[] getProducts() {
        return Arrays.copyOf(products, count);
    }

    //тоже инкапсуляция
}