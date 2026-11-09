package com.ram.fintech.ai.structured;



import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class PaymentExplanationTests {
    @Test void explanationIsTyped() {
        var result = new PaymentExplanation("SETTLEMENT", "Final transfer", List.of("Check clearing status"));
        assertEquals("SETTLEMENT", result.category());
        assertEquals(1, result.checks().size());
    }
}
