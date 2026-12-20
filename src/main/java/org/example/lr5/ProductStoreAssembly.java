package org.example.lr5;

import java.util.List;

public class ProductStoreAssembly {
    public static ProductStore create(List<String> log) {
        ProductStore base = new MapProductStore();
        ProductStore retry = new RetryingProductStore(base);
        ProductStore cache = new CachingProductStore(retry);
        return new AuditingProductStore(cache, log);
    }
}
