package org.example.lr123;

import java.time.LocalDate;

/** Источник текущей даты. Рабочая реализация берёт системные часы, в тестах подставляется заглушка. */
public interface TimeSource {
    LocalDate today();
}
