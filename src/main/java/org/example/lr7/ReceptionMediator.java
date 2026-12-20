package org.example.lr7;

public class ReceptionMediator {
    private final ReceptionForm form;
    private final ReceptionButton button;
    private final ReceptionHint hint;

    public ReceptionMediator(ReceptionForm form, ReceptionButton button, ReceptionHint hint) {
        this.form = form;
        this.button = button;
        this.hint = hint;
    }

    public void supplierChanged(String supplier) {
        form.setSupplier(supplier);
        update();
    }
    public void positionsChanged(int positions) {
        form.setPositions(positions);
        update();
    }
    public void datesChanged(boolean valid) {
        form.setDatesValid(valid);
        update();
    }
    private void update() {
        String message = "";
        if (form.supplier() == null || form.supplier().isBlank()) message = "Укажите поставщика";
        else if (form.positions() <= 0) message = "Добавьте позиции";
        else if (!form.datesValid()) message = "Проверьте даты";
        hint.setText(message);
        button.setEnabled(message.isEmpty());
    }
}
