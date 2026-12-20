package org.example.lr5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SupplierPriceSourceAdapter implements PriceSource {
    private final SupplierPriceListClient client;

    public SupplierPriceSourceAdapter(SupplierPriceListClient client) {
        this.client = Objects.requireNonNull(client);
    }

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

    private PriceEntry parse(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Expected four fields");
        }
        double price = Double.parseDouble(parts[2].trim().replace(',', '.'));
        double pounds = Double.parseDouble(parts[3].trim().replace(',', '.'));
        return new PriceEntry(parts[0].trim(), parts[1].trim(), price, pounds * 0.45359237);
    }
}
