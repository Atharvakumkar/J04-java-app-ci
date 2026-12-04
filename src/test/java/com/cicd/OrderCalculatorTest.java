package com.cicd;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderCalculatorTest {

    private final OrderCalculator calculator = new OrderCalculator();

    @Test
    void calculatesSubtotalAccurately() {
        assertEquals(100.0, calculator.calculateSubtotal(25.0, 4));
    }

    @Test
    void appliesTaxAccurately() {
        assertEquals(118.0, calculator.applyTax(100.0, 18.0));
    }

    @Test
    void throwsOnNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateSubtotal(-5.0, 2));
    }

    @Test
    void throwsOnNegativeTaxRate() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyTax(100.0, -10.0));
    }
}
