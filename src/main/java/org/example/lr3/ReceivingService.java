package org.example.lr3;

import org.example.lr2.Product;

import java.time.LocalDate;
import java.util.Objects;

public class ReceivingService {
    private final TimeSource time;
    private final RandomSource random;
    private final ProductRepository repository;
    private final int cellCount;

    public ReceivingService(TimeSource time, RandomSource random,
                            ProductRepository repository, int cellCount) {
        this.time = Objects.requireNonNull(time, "time must not be null");
        this.random = Objects.requireNonNull(random, "random must not be null");
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
        if (cellCount <= 0) {
            throw new IllegalArgumentException("Число ячеек должно быть больше нуля");
        }
        this.cellCount = cellCount;
    }

    /**
     * Принимает товар на склад и возвращает номер ячейки.
     * Товар годен по последний день срока включительно: дата окончания = производство + срок годности.
     */
    public int receive(Product product, LocalDate producedOn, int shelfLifeDays) {
        Objects.requireNonNull(product, "product must not be null");
        Objects.requireNonNull(producedOn, "producedOn must not be null");
        if (shelfLifeDays <= 0) {
            throw new IllegalArgumentException("Срок годности должен быть больше нуля");
        }

        LocalDate expiresOn = producedOn.plusDays(shelfLifeDays);
        if (time.today().isAfter(expiresOn)) {
            throw new IllegalStateException("Срок годности истёк: " + expiresOn);
        }

        int start = random.nextInt(cellCount);                 // случайная ячейка
        for (int i = 0; i < cellCount; i++) {
            int cell = (start + i) % cellCount;                // если занята, берём следующую по кругу
            if (repository.isCellFree(cell)) {
                repository.save(product, cell);
                return cell;
            }
        }
        throw new IllegalStateException("Нет свободных ячеек");
    }
}
