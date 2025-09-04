package com.workshop.invoice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvoiceCalculatorTest {
    @Test
    void calculatesInvoiceForVip() {
        InvoiceCalculator calc = new InvoiceCalculator();
        String result = calc.calc(2, 600, "en");
        assertTrue(result.startsWith("$"));
    }
}
