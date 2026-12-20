package org.example.lr7;

public class DateCheck implements ReceptionCheck {
    private final ReceptionCheck next;
    public DateCheck(ReceptionCheck next) { this.next = next; }
    public CheckResult check(ReceptionRequest request) {
        if (!request.datesValid()) return new CheckResult(false, "Истёк срок годности");
        return next.check(request);
    }
}
