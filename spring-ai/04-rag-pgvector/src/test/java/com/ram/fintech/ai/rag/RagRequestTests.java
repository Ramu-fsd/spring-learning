package com.ram.fintech.ai.rag;



import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class RagRequestTests {
    @Test void requestCarriesQuestion() {
        assertEquals("What is cutoff?", new RagController.AskRequest("What is cutoff?").question());
    }
}
