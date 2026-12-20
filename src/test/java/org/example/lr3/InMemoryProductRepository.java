package org.example.lr3;

import org.example.lr1.Product;

import java.util.HashMap;
import java.util.Map;

/** Фейк хранилища: хранит ячейки в памяти, ничего больше не делает. */
class InMemoryProductRepository implements ProductRepository {
    private final Map<Integer, Product> cells = new HashMap<>();

    @Override
    public boolean isCellFree(int cell) {
        return !cells.containsKey(cell);
    }

    @Override
    public void save(Product product, int cell) {
        cells.put(cell, product);
    }

    Product productIn(int cell) {
        return cells.get(cell);
    }

    int savedCount() {
        return cells.size();
    }
}
