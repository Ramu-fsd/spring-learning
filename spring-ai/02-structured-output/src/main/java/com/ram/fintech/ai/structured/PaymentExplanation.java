package com.ram.fintech.ai.structured;


import java.util.List;

public record PaymentExplanation(
        String category,
        String summary,
        List<String> checks
) {}
