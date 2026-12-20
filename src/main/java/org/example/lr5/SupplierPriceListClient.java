package org.example.lr5;

import java.io.IOException;

public interface SupplierPriceListClient {
    String downloadCsv() throws IOException;
}
