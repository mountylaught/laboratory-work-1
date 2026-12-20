package org.example.lr5;

import java.util.List;

public interface PriceSource {
    List<PriceEntry> loadPrices();
}
