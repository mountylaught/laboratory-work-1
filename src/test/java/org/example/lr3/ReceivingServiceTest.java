package org.example.lr3;

import org.example.lr1.Product;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.example.lr3.TestProduct.product;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReceivingServiceTest {

    private static final LocalDate PRODUCED = LocalDate.of(2026, 11, 1);   // срок 7 суток: годен по 8 ноября включительно
    private static final int CELLS = 5;

    // новый экземпляр на каждый тест: тесты не делят хранилище
    private final InMemoryProductRepository repository = new InMemoryProductRepository();

    private ReceivingService service(LocalDate today, int randomValue) {
        return new ReceivingService(
                new FixedTimeSource(today), new FixedRandomSource(randomValue), repository, CELLS);
    }

    // ---------- время (срок годности) ----------

    @Test
    void товар_принимается_в_последний_день_срока_годности() {
        ReceivingService service = service(LocalDate.of(2026, 11, 8), 0);

        int cell = service.receive(product("ml-001", 80, 1), PRODUCED, 7);

        assertEquals(0, cell);
    }

    @Test
    void товар_с_истёкшим_сроком_годности_отклоняется() {
        ReceivingService service = service(LocalDate.of(2026, 11, 9), 0);

        assertThrows(IllegalStateException.class,
                () -> service.receive(product("ml-001", 80, 1), PRODUCED, 7));
    }

    @Test
    void отклонённый_товар_не_сохраняется() {
        ReceivingService service = service(LocalDate.of(2026, 11, 9), 0);

        assertThrows(IllegalStateException.class,
                () -> service.receive(product("ml-001", 80, 1), PRODUCED, 7));

        assertEquals(0, repository.savedCount());
    }

    // ---------- случайность (выбор ячейки): оба исхода ----------

    @Test
    void товар_кладётся_в_выбранную_свободную_ячейку() {
        ReceivingService service = service(LocalDate.of(2026, 11, 2), 2);
        Product milk = product("ml-001", 80, 1);

        int cell = service.receive(milk, PRODUCED, 7);

        assertEquals(2, cell);
        assertSame(milk, repository.productIn(2));          // ---------- хранилище: цена записана ----------
    }

    @Test
    void если_выбранная_ячейка_занята_берётся_следующая() {
        repository.save(product("old", 10, 1), 2);
        ReceivingService service = service(LocalDate.of(2026, 11, 2), 2);

        int cell = service.receive(product("ml-001", 80, 1), PRODUCED, 7);

        assertEquals(3, cell);
    }

    @Test
    void после_последней_ячейки_поиск_продолжается_с_нулевой() {
        repository.save(product("old", 10, 1), 4);
        ReceivingService service = service(LocalDate.of(2026, 11, 2), 4);

        int cell = service.receive(product("ml-001", 80, 1), PRODUCED, 7);

        assertEquals(0, cell);
    }

    @Test
    void когда_свободных_ячеек_нет_товар_отклоняется() {
        for (int i = 0; i < CELLS; i++) {
            repository.save(product("old-" + i, 10, 1), i);
        }
        ReceivingService service = service(LocalDate.of(2026, 11, 2), 1);

        assertThrows(IllegalStateException.class,
                () -> service.receive(product("ml-001", 80, 1), PRODUCED, 7));
    }
}
