package org.example.lr7;

import java.util.ArrayDeque;
import java.util.Deque;

public class StockArchive {
    private final Deque<StockBook.Snapshot> snapshots = new ArrayDeque<>();
    public void save(StockBook book) { snapshots.push(book.save()); }
    public void restore(StockBook book) { book.restore(snapshots.pop()); }
}
