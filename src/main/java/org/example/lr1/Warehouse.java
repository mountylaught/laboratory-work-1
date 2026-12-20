package org.example.lr1;

import org.example.lr2.Product;

import org.example.lr2.StorageRule;

import java.util.Arrays;
import java.util.List;

public class Warehouse {
    private final Product[] products;
    private int count;
    private final List<StorageRule> rules;

    public Warehouse(int capacity, List<StorageRule> rules) {
        this.products = new Product[capacity];
        this.count = 0;
        this.rules = List.copyOf(rules);
    }

    public String addProduct(Product p) {
        if (count >= products.length) {
            throw new IllegalStateException("Склад переполнен");
        }

        for (StorageRule r : rules) {
            if (r.canStore(p)) {
                products[count++] = p;
                return r.name();
            }
        }
        throw new IllegalStateException("Нет подходящего места хранения для товара " + p.getArticul());
    }

    public Product findByArticul(String articul) {
        for (int i = 0; i < count; i++) {
            if (products[i].getArticul().equals(articul)) {
                return products[i];
            }
        }
        return null;
    }

    public boolean shipProduct(String articul, int amount) {
        Product p = findByArticul(articul);
        if (p != null) {
            p.ship(amount);
            return true;
        }
        return false;
    }

    public Product[] lowStock() {
        Product[] result = new Product[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (products[i].isBelowMinStock()) {
                result[found++] = products[i];
            }
        }
        return Arrays.copyOf(result, found);
    }

    public double totalValue() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += products[i].stockValue();
        }
        return sum;
    }

    public double totalStorageCost(int days) {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += products[i].storageCost(days);
        }
        return sum;
    }

    public void close() {
        Arrays.fill(products, 0, count, null);
        count = 0;
    }

    public Product[] getProducts() {
        return Arrays.copyOf(products, count);
    }

    public int size() {
        return count;
    }
}