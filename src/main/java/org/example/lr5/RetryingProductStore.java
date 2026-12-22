package org.example.lr5;

import org.example.lr123.Product;

//отвечает за повтор операций при временных ошибках
//он пытается выполнить операцию до трёх раз. Если возникает TemporaryStoreException, делает следующую попытку
public class RetryingProductStore implements ProductStore {
    private final ProductStore inner;

    public RetryingProductStore(ProductStore inner) {
        this.inner = inner;
    }

    public Product find(String articul) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                return inner.find(articul);
            } catch (TemporaryStoreException e) {
                if (attempt == 3) {
                    throw e;
                }
            }
        }
        throw new IllegalStateException();
    }

    public void save(Product product) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                inner.save(product);
                return;
            } catch (TemporaryStoreException e) {
                if (attempt == 3) {
                    throw e;
                }
            }
        }
    }
}
