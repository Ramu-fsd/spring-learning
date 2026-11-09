package com.ram.fintech.resilience;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SettlementController {
    private final SettlementRailService service;

    public SettlementController(SettlementRailService service) {
        this.service = service;
    }

    @GetMapping("/api/settlements/submit")
    public String submit(@RequestParam(defaultValue = "STL-1001") String transactionId,
                         @RequestParam(defaultValue = "false") boolean fail) {
        return service.submit(transactionId, fail);
    }
}
