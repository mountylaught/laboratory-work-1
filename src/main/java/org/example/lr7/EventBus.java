package org.example.lr7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class EventBus {
    private final Map<Class<?>, List<Consumer<Object>>> handlers = new HashMap<>();

    public <T> Consumer<Object> subscribe(Class<T> type, Consumer<T> handler) {
        Consumer<Object> wrapper = event -> handler.accept(type.cast(event));
        handlers.computeIfAbsent(type, key -> new ArrayList<>()).add(wrapper);
        return wrapper;
    }

    public void unsubscribe(Class<?> type, Consumer<Object> wrapper) {
        if (handlers.containsKey(type)) handlers.get(type).remove(wrapper);
    }

    public void publish(Object event) {
        List<Consumer<Object>> list = handlers.get(event.getClass());
        if (list == null) return;
        for (Consumer<Object> handler : new ArrayList<>(list)) {
            try {
                handler.accept(event);
            } catch (RuntimeException e) {
                System.err.println(e);
            }
        }
    }
}
