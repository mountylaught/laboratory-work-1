package org.example.lr6;

public class Requested implements DeliveryState {
    public DeliveryState advance() { return new InTransit(); }
}
