
package org.example.lr4;

import org.example.lr123.FrozenProduct;

import org.example.lr123.BulkProduct;
import org.example.lr123.FragileProduct;
import org.example.lr123.PerishableProduct;
import org.example.lr123.Product;
import org.example.lr123.Perishable;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductFactoryTest {

    private final ProductFactory factory = new DefaultProductFactory();

    @Test
    void shouldCreatePerishableProduct() {

        ProductSpec spec = new ProductSpec(
                "ml-001",
                "Молоко",
                80,
                100,
                20,
                1.0,
                1.0,
                7
        );

        Product product = factory.create("perishable", spec);

        assertInstanceOf(PerishableProduct.class, product);
    }

    @Test
    void shouldCreateFragileProduct() {

        ProductSpec spec = new ProductSpec(
                "vs-001",
                "Ваза",
                3000,
                5,
                1,
                2.0,
                10.0,
                150
        );

        Product product = factory.create("fragile", spec);

        assertInstanceOf(FragileProduct.class, product);
    }

    @Test
    void shouldCreateBulkProduct() {

        ProductSpec spec = new ProductSpec(
                "rc-001",
                "Рис",
                90,
                200,
                50,
                1.0,
                1.5,
                0
        );

        Product product = factory.create("bulk", spec);

        assertInstanceOf(BulkProduct.class, product);
    }

    @Test
    void shouldCreateFrozenProduct() {

        ProductSpec spec = new ProductSpec(
                "fr-001",
                "Замороженные овощи",
                250,
                50,
                10,
                1.0,
                2.0,
                0
        );

        Product product = factory.create("frozen", spec);

        assertInstanceOf(FrozenProduct.class, product);
        assertEquals(-18.0, product.maxStorageTemperature());
    }

    @Test
    void shouldRejectUnknownCategory() {

        ProductSpec spec = new ProductSpec(
                "xx-001",
                "Неизвестный товар",
                100,
                10,
                1,
                1.0,
                1.0,
                0
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> factory.create("unknown", spec)
        );
    }
}
