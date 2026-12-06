package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Product createBulkProduct(String articul, double price, int quantity) {
        return new BulkProduct(articul, "Рис", price, quantity, 0, 1.0);
    }

    @Test
    void положительная_цена_принимается() {
        Product product = createBulkProduct("rice-1", 0.01, 0);
        assertEquals(0.01, product.getPrice(), 0.000001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.01, -100.0})
    void нулевая_или_отрицательная_цена_отклоняется(double price) {
        assertThrows(IllegalArgumentException.class,
                () -> createBulkProduct("rice-1", price, 1));
    }

    @Test
    void нулевое_количество_допускается() {
        Product product = createBulkProduct("rice-1", 100.0, 0);
        assertEquals(0, product.getQuantity());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -2, -10})
    void отрицательное_количество_отклоняется(int quantity) {
        assertThrows(IllegalArgumentException.class,
                () -> createBulkProduct("rice-1", 100.0, quantity));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   "})
    void пустой_или_состоящий_из_пробелов_артикул_отклоняется(String articul) {
        assertThrows(IllegalArgumentException.class,
                () -> createBulkProduct(articul, 100.0, 1));
    }

    @Test
    void артикул_сохраняется_после_создания_и_отгрузки() {
        Product product = createBulkProduct("rice-1", 100.0, 5);
        product.ship(2);
        assertEquals("rice-1", product.getArticul());
    }

    @Test
    void стоимость_хранения_скоропортящегося_товара_учитывает_надбавку() {
        Product product = new PerishableProduct(
                "milk-1", "Молоко", 80, 10, 0, 1.0, 2.0, 7);
        assertEquals(65.0, product.storageCost(5), 0.000001);
    }

    @Test
    void стоимость_хранения_хрупкого_товара_учитывает_упаковку() {
        Product product = new FragileProduct(
                "vase-1", "Ваза", 3000, 10, 0, 2.0, 2.0, 3.0);
        assertEquals(80.0, product.storageCost(5), 0.000001);
    }

    @Test
    void стоимость_хранения_весового_товара_учитывает_надбавку() {
        Product product = new BulkProduct(
                "rice-1", "Рис", 90, 10, 0, 2.0);
        assertEquals(51.0, product.storageCost(5), 0.000001);
    }

    @Test
    void цена_с_ндс_рассчитывается_по_ставке_из_Product() {
        Product product = createBulkProduct("rice-1", 100.0, 1);
        assertEquals(122.0, product.priceWithTax(), 0.000001);
    }
}
