package com.ram.fintech.integration.router;


import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Component;
@Component
public class SettlementHandlers {
    @ServiceActivator(inputChannel = "domesticSettlementChannel")
    public String domestic(String value) { return "DOMESTIC-RAIL:" + value; }
    @ServiceActivator(inputChannel = "internationalSettlementChannel")
    public String international(String value) { return "INTERNATIONAL-RAIL:" + value; }
}
