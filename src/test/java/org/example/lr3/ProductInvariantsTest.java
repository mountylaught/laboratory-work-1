package org.example.lr3;

import org.example.lr2.Product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.example.lr3.TestProduct.product;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductInvariantsTest {

    //цена больше нуля

    @Test
    void товар_с_минимальной_ценой_создается() {
        Product product = product("a-1", 0.01, 1);

        assertEquals(0.01, product.getPrice(), 1e-9);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -0.01, -100})
    void недопустимая_цена_отклоняется(double price) {
        assertThrows(IllegalArgumentException.class, () -> product("a-1", price, 1));
    }

    //количество не отрицательное

    @Test
    void нулевое_количество_допустимо() {
        Product product = product("a-1", 100, 0);

        assertEquals(0, product.getQuantity());
    }

    @Test
    void отрицательное_количество_отклоняется() {
        assertThrows(IllegalArgumentException.class, () -> product("a-1", 100, -1));
    }

    //артикул не пустой и не имеется

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void пустой_артикул_отклоняется(String articul) {
        assertThrows(IllegalArgumentException.class, () -> product(articul, 100, 1));
    }

    @Test
    void артикул_не_меняется_после_отгрузки() {
        Product product = product("a-1", 100, 5);

        product.ship(2);

        assertEquals("a-1", product.getArticul());
    }

    //отгрузка

    @Test
    void отгрузка_части_остатка_уменьшает_количество() {
        Product product = product("a-1", 100, 5);

        product.ship(2);

        assertEquals(3, product.getQuantity());
    }

    @Test
    void отгрузка_больше_остатка_отклоняется() {
        Product product = product("a-1", 100, 5);

        assertThrows(IllegalStateException.class, () -> product.ship(6));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void отгрузка_неположительного_количества_отклоняется(int amount) {
        Product product = product("a-1", 100, 5);

        assertThrows(IllegalArgumentException.class, () -> product.ship(amount));
    }

    //налог

    @Test
    void цена_с_налогом_включает_налог() {
        Product product = product("a-1", 100, 1);

        assertEquals(122.0, product.priceWithTax(), 1e-9);   // 100 × (1 + 0.22), посчитано вручную
    }

    @Test
    void отгрузка_всего_остатка_разрешена() {
        Product product = product("a-1", 100, 5);

        product.ship(5);

        assertEquals(0, product.getQuantity());
    }

}
