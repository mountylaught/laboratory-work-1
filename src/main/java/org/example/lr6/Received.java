package org.example.lr6;

public class Received implements DeliveryState {
    public DeliveryState advance() { throw new IllegalStateException(); }
}
