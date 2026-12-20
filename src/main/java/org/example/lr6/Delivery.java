package org.example.lr6;

public class Delivery {
    private DeliveryState state = new Requested();
    public void advance() { state = state.advance(); }
    public void accept() { state = state.accept(); }
    public void reject() { state = state.reject(); }
    public void post() { state = state.post(); }
    public boolean received() { return state instanceof Received; }
}
