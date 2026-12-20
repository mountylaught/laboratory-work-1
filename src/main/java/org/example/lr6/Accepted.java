package org.example.lr6;

public class Accepted implements DeliveryState {
    public DeliveryState post() { return new Received(); }
    public DeliveryState advance() { throw new IllegalStateException(); }
}
