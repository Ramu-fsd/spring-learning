package com.ram.fintech.feign;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class LedgerLookupController {
    private final LedgerClient ledgerClient;

    public LedgerLookupController(LedgerClient ledgerClient) {
        this.ledgerClient = ledgerClient;
    }

    @GetMapping("/api/lookup/{accountId}")
    public Map<String, Object> lookup(@PathVariable String accountId) {
        return ledgerClient.getAccount(accountId);
    }
}
