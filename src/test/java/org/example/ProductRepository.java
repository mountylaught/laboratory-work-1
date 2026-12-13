package org.example;

/** Хранилище мест хранения: какие ячейки свободны и что в них лежит. */
public interface ProductRepository {
    boolean isCellFree(int cell);
    void save(Product product, int cell);
}
