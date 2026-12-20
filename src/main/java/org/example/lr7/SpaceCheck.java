package org.example.lr7;

public class SpaceCheck implements ReceptionCheck {
    private final ReceptionCheck next;
    public SpaceCheck(ReceptionCheck next) { this.next = next; }
    public CheckResult check(ReceptionRequest request) {
        if (!request.spaceAvailable()) return new CheckResult(false, "Недостаточно места");
        return next.check(request);
    }
}
