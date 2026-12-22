package org.example.lr5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SupplierPriceSourceAdapter implements PriceSource {
    private final SupplierPriceListClient client;

    //конструктор, который проверяет, что нам не передали null
    public SupplierPriceSourceAdapter(SupplierPriceListClient client) {
        this.client = Objects.requireNonNull(client);
    }

    //1. Вызывает downloadCsv() и получает прайс-лист обычным текстом.
    //2. Разбивает текст на отдельные строки.
    //3. Каждую строку разделяет по ;, чтобы получить артикул, название, цену и вес.
    //4. Преобразует цену в число, а вес из фунтов в килограммы (умножает на 0.45359237).
    //5. Создаёт объект PriceEntry с уже правильными данными и добавляет его в список.
    public List<PriceEntry> loadPrices() {
        try {
            String csv = client.downloadCsv();
            List<PriceEntry> result = new ArrayList<>();
            String[] lines = csv.split("\\R");
            for (int i = 0; i < lines.length; i++) {
                if (!lines[i].isBlank()) {
                    try {
                        result.add(parse(lines[i]));
                    } catch (IllegalArgumentException e) {
                        throw new PriceSourceException("Invalid line " + (i + 1), e);
                    }
                }
            }
            return List.copyOf(result);
        } catch (IOException e) {
            throw new PriceSourceException("Supplier unavailable", e);
        }
    }

    //делит строку на массив элементов, если плей вышло не 4 то ошибка, т.к в интерфейсе 4 параметра
    //trim убирает пробелы
    //parsedouble превращает текст в число
    private PriceEntry parse(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Expected four fields");
        }
        double price = Double.parseDouble(parts[2].trim().replace(',', '.'));
        double pounds = Double.parseDouble(parts[3].trim().replace(',', '.'));
        //по итогу создаем новый объект
        return new PriceEntry(parts[0].trim(), parts[1].trim(), price, pounds * 0.45359237);
    }
}
