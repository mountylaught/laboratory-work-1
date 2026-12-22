package org.example.lr5;

import java.io.IOException;

//это интерфейс внешнего поставщика
//метод downloadCsv() возвращает прайс-лист в формате CSV
//throws IOException предупреждает, что при скачивании может возникнуть ошибка ввода-вывода
public interface SupplierPriceListClient {
    String downloadCsv() throws IOException;
}
