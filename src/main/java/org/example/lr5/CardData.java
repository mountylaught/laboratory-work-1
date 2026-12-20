package org.example.lr5;

import java.util.List;

public record CardData(String description, List<String> images) {
    public CardData {
        images = List.copyOf(images);
    }
}
