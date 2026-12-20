package org.example.lr5;

import java.util.List;

public class LazyProductCard implements ProductCard {
    private final String articul;
    private final CardLoader loader;
    private RealProductCard real;

    public LazyProductCard(String articul, CardLoader loader) {
        this.articul = articul;
        this.loader = loader;
    }

    private RealProductCard real() {
        if (real == null) {
            real = new RealProductCard(articul, loader);
        }
        return real;
    }

    public String articul() {
        return articul;
    }

    public String description() {
        return real().description();
    }

    public List<String> images() {
        return real().images();
    }
}
