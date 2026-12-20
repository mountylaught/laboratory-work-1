package org.example.lr7;

public class InvoiceCheck implements ReceptionCheck {
    private final ReceptionCheck next;
    public InvoiceCheck(ReceptionCheck next) { this.next = next; }
    public CheckResult check(ReceptionRequest request) {
        if (!request.invoiceValid()) return new CheckResult(false, "Неверная накладная");
        return next.check(request);
    }
}
