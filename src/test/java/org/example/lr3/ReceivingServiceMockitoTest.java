package org.example.lr3;

import org.example.lr2.Product;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.example.lr3.TestProduct.product;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ReceivingServiceMockitoTest {

    private static final LocalDate PRODUCED = LocalDate.of(2026, 11, 1);

    /** То же, что тест с истёкшим сроком, плюс проверка: в хранилище ничего не записано. */
    @Test
    void товар_с_истёкшим_сроком_годности_отклоняется() {
        TimeSource time = mock(TimeSource.class);
        when(time.today()).thenReturn(LocalDate.of(2026, 11, 9));
        ProductRepository repository = mock(ProductRepository.class);
        ReceivingService service = new ReceivingService(time, mock(RandomSource.class), repository, 5);

        assertThrows(IllegalStateException.class,
                () -> service.receive(product("ml-001", 80, 1), PRODUCED, 7));

        verify(repository, never()).save(any(), anyInt());
    }

    /** То же, что тест выбора ячейки, плюс проверка взаимодействия: сохранение вызвано ровно один раз. */
    @Test
    void принятый_товар_сохраняется_ровно_один_раз_в_выбранную_ячейку() {
        TimeSource time = mock(TimeSource.class);
        when(time.today()).thenReturn(LocalDate.of(2026, 11, 2));
        RandomSource random = mock(RandomSource.class);
        when(random.nextInt(5)).thenReturn(2);
        ProductRepository repository = mock(ProductRepository.class);
        when(repository.isCellFree(2)).thenReturn(true);       // по умолчанию мок вернул бы false
        ReceivingService service = new ReceivingService(time, random, repository, 5);
        Product milk = product("ml-001", 80, 1);

        int cell = service.receive(milk, PRODUCED, 7);

        assertEquals(2, cell);
        verify(repository, times(1)).save(milk, 2);
    }
}
