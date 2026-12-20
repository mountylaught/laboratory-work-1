package org.example.lr6;

public class InTransit implements DeliveryState {
    public DeliveryState advance() { return new AtReception(); }
}
