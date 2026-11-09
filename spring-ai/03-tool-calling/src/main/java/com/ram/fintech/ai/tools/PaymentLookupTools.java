package com.ram.fintech.ai.tools;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class PaymentLookupTools {

    private static final Map<String, String> PAYMENT_STATUS = Map.of(
            "PAY-1001", "SETTLED",
            "PAY-1002", "PENDING",
            "PAY-1003", "REJECTED"
    );

    @Tool(description = "Look up the status of a synthetic payment by its reference. This tool is read-only.")
    public String lookupPaymentStatus(String paymentReference) {
        return PAYMENT_STATUS.getOrDefault(paymentReference, "NOT_FOUND");
    }
}
