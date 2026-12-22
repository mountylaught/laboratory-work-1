package org.example.lr5;

//сообщает об ошибке получения или обработки прайса
public class PriceSourceException extends RuntimeException {
    public PriceSourceException(String message, Throwable cause) {
        super(message, cause);
    }
}
