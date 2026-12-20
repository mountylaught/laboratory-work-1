package org.example.lr6;

public class InventoryReport {
    private final ActFormat format;
    public InventoryReport(ActFormat format) { this.format = format; }
    public String build(int counted, int expected) {
        return format.format(counted, counted - expected);
    }
}
