package org.example.lr3;

import org.example.lr1.Product;

/** Рабочее хранилище: ячейки склада в массиве. */
public class CellProductRepository implements ProductRepository {
    private final Product[] cells;

    public CellProductRepository(int cellCount) {
        this.cells = new Product[cellCount];
    }

    @Override
    public boolean isCellFree(int cell) {
        return cells[cell] == null;
    }

    @Override
    public void save(Product product, int cell) {
        cells[cell] = product;
    }
}
