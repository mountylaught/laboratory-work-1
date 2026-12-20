package org.example.lr7;

import java.util.ArrayList;
import java.util.List;

public class StockPublisher {
    private final List<StockListener> listeners = new ArrayList<>();
    private final List<String> errors = new ArrayList<>();

    public void subscribe(StockListener listener) { listeners.add(listener); }
    public void unsubscribe(StockListener listener) { listeners.remove(listener); }
    public List<String> errors() { return List.copyOf(errors); }

    public void publish(StockChanged event) {
        for (StockListener listener : new ArrayList<>(listeners)) {
            try {
                listener.onChange(event);
            } catch (RuntimeException e) {
                errors.add(e.toString());
            }
        }
    }
}
