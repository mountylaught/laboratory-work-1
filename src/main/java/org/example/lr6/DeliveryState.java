package org.example.lr6;

public interface DeliveryState {
    DeliveryState advance();
    default DeliveryState accept() { throw new IllegalStateException(); }
    default DeliveryState reject() { throw new IllegalStateException(); }
    default DeliveryState post() { throw new IllegalStateException(); }
}
