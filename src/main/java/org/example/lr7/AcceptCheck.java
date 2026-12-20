package org.example.lr7;

public class AcceptCheck implements ReceptionCheck {
    public CheckResult check(ReceptionRequest request) { return new CheckResult(true, ""); }
}
