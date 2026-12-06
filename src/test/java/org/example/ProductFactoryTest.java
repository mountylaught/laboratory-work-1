
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductFactoryTest {

    private DefaultProductFactory createFactory() {
        DefaultProductFactory factory = new DefaultProductFactory();

        factory.register("perishable", s -> new PerishableProduct(
                s.articul(),
                s.name(),
                s.price(),
                s.quantity(),
                s.minStock(),
                s.weight(),
                s.volume(),
                (int) s.extra()
        ));

        factory.register("fragile", s -> new FragileProduct(
                s.articul(),
                s.name(),
                s.price(),
                s.quantity(),
                s.minStock(),
                s.weight(),
                s.volume(),
                s.extra()
        ));

        factory.register("bulk", s -> new BulkProduct(
                s.articul(),
                s.name(),
                s.price(),
                s.quantity(),
                s.minStock(),
                s.volume()
        ));

        factory.register("frozen", s -> new FrozenProduct(
                s.articul(),
                s.name(),
                s.price(),
                s.quantity(),
                s.minStock(),
                s.weight(),
                s.volume()
        ));

        return factory;
    }

    @Test
    void shouldCreatePerishableProduct() {
        ProductFactory factory = createFactory();

        Product product = factory.create("perishable",
                new ProductSpec("ml-001", "Молоко", 80, 100, 20, 1.0, 1.0, 7));

        assertInstanceOf(PerishableProduct.class, product);
    }

    @Test
    void shouldCreateFragileProduct() {
        ProductFactory factory = createFactory();

        Product product = factory.create("fragile",
                new ProductSpec("vs-001", "Ваза", 3000, 5, 1, 2.0, 10.0, 150));

        assertInstanceOf(FragileProduct.class, product);
    }

    @Test
    void shouldCreateBulkProduct() {
        ProductFactory factory = createFactory();

        Product product = factory.create("bulk",
                new ProductSpec("rc-001", "Рис", 90, 200, 50, 1.0, 1.5, 0));

        assertInstanceOf(BulkProduct.class, product);
    }

    @Test
    void shouldCreateFrozenProduct() {
        ProductFactory factory = createFactory();

        Product product = factory.create("frozen",
                new ProductSpec("fr-001", "Замороженная рыба",
                        500, 20, 5, 2.0, 3.0, 0));

        assertInstanceOf(FrozenProduct.class, product);

        FrozenProduct frozenProduct = (FrozenProduct) product;

        assertEquals(-18.0, frozenProduct.maxStorageTemperature());
    }

    @Test
    void shouldRejectUnknownCategory() {
        ProductFactory factory = createFactory();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> factory.create("gold",
                        new ProductSpec("g-001", "Золото", 5000, 10, 1, 1.0, 1.0, 0))
        );

        assertTrue(exception.getMessage().contains("gold"));
    }
}
