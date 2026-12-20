package org.example.lr6;

public class AtReception implements DeliveryState {
    public DeliveryState accept() { return new Accepted(); }
    public DeliveryState reject() { return new Rejected(); }
    public DeliveryState advance() { throw new IllegalStateException(); }
}
