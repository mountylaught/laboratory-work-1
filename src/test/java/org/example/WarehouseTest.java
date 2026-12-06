package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class WarehouseTest {

    private Warehouse createWarehouse() {
        return new Warehouse(10, List.of(new ShelfRule()));
    }

    @Test
    void отгрузка_всего_остатка_разрешена() {
        Warehouse warehouse = createWarehouse();
        Product product = new BulkProduct("rice-1", "Рис", 90, 5, 0, 1.0);
        warehouse.addProduct(product);

        boolean shipped = warehouse.shipProduct("rice-1", 5);

        assertTrue(shipped);
        assertEquals(0, product.getQuantity());
    }

    @Test
    void стоимость_склада_учитывает_каждый_товар() {
        Warehouse warehouse = createWarehouse();
        Product first = new BulkProduct("rice-1", "Рис", 100, 2, 0, 1.0);
        Product second = new BulkProduct("buckwheat-1", "Гречка", 50, 3, 0, 1.0);
        warehouse.addProduct(first);
        warehouse.addProduct(second);

        assertEquals(350.0, warehouse.totalValue(), 0.000001);
    }
}
