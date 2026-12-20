package org.example.lr5;

import java.util.List;

public class RealProductCard implements ProductCard {
    private final String articul;
    private final CardData data;

    public RealProductCard(String articul, CardLoader loader) {
        this.articul = articul;
        this.data = loader.load(articul);
    }

    public String articul() {
        return articul;
    }

    public String description() {
        return data.description();
    }

    public List<String> images() {
        return data.images();
    }
}
