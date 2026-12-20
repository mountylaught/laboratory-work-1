package org.example.lr6;

public class Rejected implements DeliveryState {
    public DeliveryState advance() { throw new IllegalStateException(); }
}
