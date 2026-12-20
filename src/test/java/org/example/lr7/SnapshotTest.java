package org.example.lr7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SnapshotTest {
    @Test void восстанавливает_независимый_снимок() {
        StockBook book = new StockBook();
        book.set("A", 10);
        StockArchive archive = new StockArchive();
        archive.save(book);
        book.set("A", 3);
        book.set("B", 5);
        archive.restore(book);
        assertEquals(10, book.get("A"));
        assertEquals(0, book.get("B"));
    }
}
