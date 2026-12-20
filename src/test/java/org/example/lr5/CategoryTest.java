package org.example.lr5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {
    @Test
    void считает_стоимость_вложенных_категорий() {
        Category root = new Category();
        Category food = new Category();
        Category tea = new Category();
        tea.add(new StockItem("A", 10, 3));
        food.add(tea);
        food.add(new StockItem("B", 20, 2));
        root.add(food);
        assertEquals(70, root.total(), 0.00001);
    }

    @Test
    void отклоняет_циклы() {
        Category root = new Category();
        Category child = new Category();
        root.add(child);
        assertThrows(IllegalArgumentException.class, () -> root.add(root));
        assertThrows(IllegalArgumentException.class, () -> child.add(root));
    }

    @Test
    void удаляет_дочерний_элемент() {
        Category category = new Category();
        StockItem item = new StockItem("A", 5, 2);
        category.add(item);
        category.remove(item);
        assertEquals(0, category.total(), 0.00001);
    }
}
