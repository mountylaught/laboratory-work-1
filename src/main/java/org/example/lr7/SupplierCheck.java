package org.example.lr7;

public class SupplierCheck implements ReceptionCheck {
    private final ReceptionCheck next;
    public SupplierCheck(ReceptionCheck next) { this.next = next; }
    public CheckResult check(ReceptionRequest request) {
        if (!request.supplierValid()) return new CheckResult(false, "Поставщик не подтверждён");
        return next.check(request);
    }
}
