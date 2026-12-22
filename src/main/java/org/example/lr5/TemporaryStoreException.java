package org.example.lr5;

//специальное исключение, обозначающее временную ошибку хранилища
//именно его отслеживает RetryingProductStore
public class TemporaryStoreException extends RuntimeException {
    public TemporaryStoreException(String message) {
        super(message);
    }
}
