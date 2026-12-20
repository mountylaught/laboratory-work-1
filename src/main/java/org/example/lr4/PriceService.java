package org.example.lr4;

import org.example.lr123.Product;

public class PriceService {

    private final PriceCatalog catalog;

    public PriceService(PriceCatalog catalog) {
        this.catalog = catalog;
    }

    public double priceWithVat(String articul) {
        return catalog.getPrice(articul)
                * (1 + Product.VAT);
    }
}
