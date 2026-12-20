package org.example.lr2;

import org.example.lr1.Dimensions;

// А зачем он асбтрактный?
public abstract class Product {

    // где виден default, он виден всем в данном пакете (группа связанных классов)
    public static final double VAT = 0.22;
    public static final double DEFAULT_MAX_TEMPERATURE = 25.0;
    public static final double STORAGE_RATE = 0.5;
    private static int totalCreated = 0;

    private final String articul;
    private String name; // Поч с большой буквы??? Потому что это ссылочный тип данных (класс)
    private double price;
    private int quantity;
    private double minStock;
    private Dimensions dimensions;

    // Как работают абстрактные классы, объекты, поля и методы
    //абстрактный класс - это шаблон для наследников
    //если класс содержит хотя бы один абстрактный метод, то этот класс абстрактный
    //создать объект нельзя, но есть исключения: через анонимный класс, через наследника
    //методы обязаны быть переопределены в наследниках
    //полей типо нет
    //анонимный класс- без имени и объявляется на в одном месте на лету, когда нужна одноразовая реализация интерфейса или абстрактного класса
    public Product(String articul, String name, double price, int quantity, double minStock, double weight, double volume, boolean fragile) {

        if (articul == null || articul.isBlank()) {
            //Что это такое, это вызов исключения которые прерывает выполнение текущего кода и сообщает об ошибочной ситуации при передаче неправильных параметров
            throw new IllegalArgumentException("Артикул не может быть пустым");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
        if(name.isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (minStock < 0) {
            throw new IllegalArgumentException("Минимальное количество на складе не может быть отрицательным");
        }

        this.articul = articul;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.minStock = minStock;
        this.dimensions = new Dimensions(weight, volume, fragile);

        totalCreated++;
    }

    protected abstract double surcharge(double baseCost, int days);

    public final double storageCost(int days) {
        if(days <= 0) {
            throw new IllegalArgumentException("Количество дней не может быть отрицательным или равно нулю ");
        }
        double base = STORAGE_RATE * dimensions.getVolume() * quantity * days;
        return base + surcharge(base, days);
    }

    public double maxStorageTemperature() {
        return DEFAULT_MAX_TEMPERATURE;
    }

    public double stockValue() {
        return price * quantity;
    }

    public boolean isBelowMinStock() {
        return quantity < minStock;
    }

    public static int getTotalCreated() {
        return totalCreated;
    }

    public double priceWithTax() {
        return price * (1 + VAT);
    }

    public double priceWithTax(double rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("Ставка налога не может быть отрицательной");
        }
        return price * (1 + rate);
    }

    public void ship(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Количество должно быть > 0");
        }
        if (amount > this.quantity) {
            throw new IllegalStateException("Нельзя отгрузить больше, чем есть на складе");
        }

        this.quantity -= amount;
    }

    public String getArticul() { return articul; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public Dimensions getDimensions() { return dimensions; }

    public String toString() {
        return String.format("Товар [%s] '%s': цена=%.2f, шт=%d", articul, name, price, quantity);
    }
}
