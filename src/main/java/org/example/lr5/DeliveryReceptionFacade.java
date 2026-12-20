package org.example.lr5;

public class DeliveryReceptionFacade {
    private final DeliveryValidator validator;
    private final ReceiptStore store;
    private final StockCalculator calculator;
    private final DeliveryNotifier notifier;

    public DeliveryReceptionFacade(DeliveryValidator validator, ReceiptStore store,
                                   StockCalculator calculator, DeliveryNotifier notifier) {
        this.validator = validator;
        this.store = store;
        this.calculator = calculator;
        this.notifier = notifier;
    }

    public int receiveDelivery(Delivery delivery) {
        validator.validate(delivery);
        store.receive(delivery);
        try {
            int total = calculator.calculate();
            notifier.notifyReceived(delivery);
            return total;
        } catch (RuntimeException e) {
            store.cancel(delivery);
            calculator.calculate();
            throw e;
        }
    }
}
