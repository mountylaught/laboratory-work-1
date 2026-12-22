package org.example.lr5;

import org.example.lr123.Product;

import java.util.List;

//отвечает за журналирование
public class AuditingProductStore implements ProductStore {
    private final ProductStore inner;
    private final List<String> log;

    public AuditingProductStore(ProductStore inner, List<String> log) {
        this.inner = inner;
        this.log = log;
    }

    public Product find(String articul) {
        log.add("find " + articul);
        return inner.find(articul);
    }

    public void save(Product product) {
        log.add("save " + product.getArticul());
        inner.save(product);
    }
}
