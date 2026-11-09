package com.ram.fintech.ai.tools;



import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PaymentLookupToolsTests {
    @Test void lookupReturnsSyntheticStatus() {
        var tools = new PaymentLookupTools();
        assertEquals("PENDING", tools.lookupPaymentStatus("PAY-1002"));
        assertEquals("NOT_FOUND", tools.lookupPaymentStatus("PAY-9999"));
    }
}
