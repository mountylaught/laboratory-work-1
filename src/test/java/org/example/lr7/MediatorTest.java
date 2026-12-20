package org.example.lr7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MediatorTest {
    @Test void обновляет_кнопку_и_подсказку() {
        ReceptionForm form = new ReceptionForm();
        ReceptionButton button = new ReceptionButton();
        ReceptionHint hint = new ReceptionHint();
        ReceptionMediator mediator = new ReceptionMediator(form, button, hint);
        mediator.supplierChanged("Supplier");
        assertEquals("Добавьте позиции", hint.text());
        mediator.positionsChanged(2);
        assertEquals("Проверьте даты", hint.text());
        mediator.datesChanged(true);
        assertTrue(button.enabled());
        mediator.supplierChanged("");
        assertFalse(button.enabled());
    }
}
