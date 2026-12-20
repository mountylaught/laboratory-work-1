package org.example.lr3;

import org.example.lr2.Product;
import org.example.lr1.Warehouse;
import org.example.lr2.ShelfRule;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.example.lr3.TestProduct.product;
import static org.example.lr3.TestProduct.product;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WarehouseTest {

    @Test
    void итоговая_стоимость_склада_суммирует_все_товары() {
        Warehouse warehouse = new Warehouse(10, List.of(new ShelfRule()));
        warehouse.addProduct(product("a", 100, 2));   // 200
        warehouse.addProduct(product("b", 50, 3));    // 150
        warehouse.addProduct(product("c", 10, 1));    // 10

        assertEquals(360.0, warehouse.totalValue(), 1e-9);
    }
}
