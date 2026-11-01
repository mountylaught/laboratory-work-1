package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // --- сборка программы: единственное место, где называются конкретные классы ---
        List<StorageRule> rules = List.of(new SafeRule(50_000), new ShelfRule(), new FridgeRule(4));
        Warehouse warehouse = new Warehouse(10, rules);

        Product milk = new PerishableProduct("ml-001", "Молоко", 80, 100, 20, 1.0, 1.0, 7);
        Product vase = new FragileProduct("vs-001", "Ваза", 3000, 5, 1, 2.0, 10.0, 150);
        Product rice = new BulkProduct("rc-001", "Рис", 90, 200, 50, 1.5);
        Product watch = new FragileProduct("wt-001", "Часы", 120_000, 2, 1, 0.1, 0.2, 500);
        // --- конец сборки ---

        System.out.println("== Размещение (задание 3) ==");
        for (Product p : new Product[]{milk, vase, rice, watch}) {
            System.out.println(p.getName() + " -> " + warehouse.addProduct(p));
        }

        System.out.println("== Стоимость хранения за 30 суток (задание 2) ==");
        for (Product p : warehouse.getProducts()) {
            System.out.println(p.getName() + ": " + p.storageCost(30));
        }
        System.out.println("Итого: " + warehouse.totalStorageCost(30));

        System.out.println("== Инварианты ЛР1 ==");
        System.out.println("Всего товаров создано: " + Product.getTotalCreated());
        try {
            new FragileProduct(" ", "Чашка", 100, 1, 0, 0.3, 0.5, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Отбито: " + e.getMessage());
        }
        try {
            new BulkProduct("rc-002", "Гречка", -5, 10, 0, 1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Отбито: " + e.getMessage());
        }
        try {
            new PerishableProduct("ml-002", "Кефир", 70, 10, 0, 1.0, 1.0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Отбито: " + e.getMessage());
        }
        try {
            rice.ship(500);
        } catch (IllegalStateException e) {
            System.out.println("Отбито: " + e.getMessage());
        }
        System.out.println("Риса осталось: " + rice.getQuantity());

        System.out.println("== Операции склада ==");
        System.out.println("Стоимость товаров на складе: " + warehouse.totalValue());
        System.out.println("Ниже минимального остатка: " + warehouse.lowStock().length);
        warehouse.shipProduct("ml-001", 85);
        System.out.println("Ниже минимального остатка после отгрузки: " + warehouse.lowStock()[0].getName());

        System.out.println("== Агрегация: закрытие склада (задание 1) ==");
        warehouse.close();
        System.out.println("Товаров на складе: " + warehouse.size());
        System.out.println("Карточка жива: " + milk.getName() + ", осталось " + milk.getQuantity());

        System.out.println("== Композиция вместо наследования (задание 4) ==");
        ComposedProduct a = new ComposedProduct("cp-1", "Хрупкий скоропортящийся весовой", 100, 10, 2.0,
                new FragileHandling(5), new Perishable(3), new ByKilogram());
        ComposedProduct b = new ComposedProduct("cp-2", "Обычный", 100, 10, 2.0,
                new StandardHandling(), new NonPerishable(), new ByUnit());
        System.out.println(a.storageCost(10));
        System.out.println(b.storageCost(10));
    }
}
