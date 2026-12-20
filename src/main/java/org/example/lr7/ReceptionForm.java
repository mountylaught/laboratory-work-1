package org.example.lr7;

public class ReceptionForm {
    private final SupplierField supplier = new SupplierField();
    private final PositionsField positions = new PositionsField();
    private final DatesField dates = new DatesField();
    public void setSupplier(String value) { supplier.set(value); }
    public void setPositions(int value) { positions.set(value); }
    public void setDatesValid(boolean valid) { dates.set(valid); }
    public String supplier() { return supplier.get(); }
    public int positions() { return positions.get(); }
    public boolean datesValid() { return dates.isValid(); }
}