package org.example.lr5;

import java.util.List;

//интерфейс программы для получения цен
public interface PriceSource {
    List<PriceEntry> loadPrices();
}
