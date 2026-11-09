package com.ram.fintech.integration.router;


import org.springframework.integration.annotation.MessagingGateway;
@MessagingGateway(defaultRequestChannel = "settlementInputChannel")
public interface SettlementGateway { String route(String instruction); }
