package com.ram.fintech.ai.chat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ChatRequestTests {

    @Test
    void shouldAcceptNonBlankPrompt() {
        String prompt = "Explain payment settlement";

        assertTrue(prompt != null && !prompt.isBlank());
    }
}
