package org.example.lr7;

import java.util.ArrayList;
import java.util.List;

public class MovementLog implements StockListener {
    private final List<StockChanged> events = new ArrayList<>();
    public void onChange(StockChanged event) { events.add(event); }
    public int count() { return events.size(); }
}
