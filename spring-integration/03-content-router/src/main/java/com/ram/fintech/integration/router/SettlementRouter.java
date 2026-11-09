package com.ram.fintech.integration.router;


import org.springframework.integration.annotation.Router;
import org.springframework.stereotype.Component;
@Component
public class SettlementRouter {
    @Router(inputChannel = "settlementInputChannel")
    public String route(String instruction) {
        return instruction.startsWith("INT-")
                ? "internationalSettlementChannel" : "domesticSettlementChannel";
    }
}
