package org.example.lr5;

import java.util.List;

//cоздаёт и соединяет все декораторы
//В результате получается цепочка:
//Auditing → Caching → Retrying → MapProductStore
//1. AuditingProductStore записывает поиск в журнал.
//2. CachingProductStore проверяет наличие товара в кеше.
//3. Если товара нет, запрос передаётся дальше.
//4. RetryingProductStore выполняет поиск с возможностью повторения.
//5. MapProductStore ищет товар в HashMap.
//6. Найденный товар возвращается обратно через цепочку.
public class ProductStoreAssembly {
    public static ProductStore create(List<String> log) {
        ProductStore base = new MapProductStore();
        ProductStore retry = new RetryingProductStore(base);
        ProductStore cache = new CachingProductStore(retry);
        return new AuditingProductStore(cache, log);
    }
}
