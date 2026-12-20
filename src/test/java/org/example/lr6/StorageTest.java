package org.example.lr6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StorageTest {
    @Test void меняет_тариф_хранения() {
        Storage storage = new Storage(new VolumeRate());
        assertEquals(120, storage.cost(2, 3, 3), 0.001);
        storage.setRate(new WeightRate());
        assertEquals(18, storage.cost(2, 3, 3), 0.001);
    }
    @Test void считает_стоимость_по_прогрессивному_тарифу() {
        assertEquals(130, new ProgressiveRate().cost(0, 0, 12), 0.001);
    }
    @Test void отклоняет_отрицательные_значения() {
        assertThrows(IllegalArgumentException.class,
                () -> new Storage(new VolumeRate()).cost(-1, 0, 1));
    }
}
