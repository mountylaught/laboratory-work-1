package org.example.lr123;

import java.time.LocalDate;

/** Заглушка времени: всегда возвращает заданную дату. */
class FixedTimeSource implements TimeSource {
    private final LocalDate today;

    FixedTimeSource(LocalDate today) {
        this.today = today;
    }

    @Override
    public LocalDate today() {
        return today;
    }
}
