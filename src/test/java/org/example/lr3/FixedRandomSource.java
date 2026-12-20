package org.example.lr3;

/** Заглушка случайности: всегда возвращает заданное число. */
class FixedRandomSource implements RandomSource {
    private final int value;

    FixedRandomSource(int value) {
        this.value = value;
    }

    @Override
    public int nextInt(int bound) {
        return value;
    }
}
