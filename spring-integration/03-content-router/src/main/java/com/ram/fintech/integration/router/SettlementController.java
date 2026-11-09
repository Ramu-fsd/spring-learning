package com.ram.fintech.integration.router;


import org.springframework.web.bind.annotation.*;
@RestController
public class SettlementController {
    private final SettlementGateway gateway;
    public SettlementController(SettlementGateway gateway) { this.gateway = gateway; }
    @GetMapping("/api/settlements/route")
    public String route(@RequestParam String instruction) { return gateway.route(instruction); }
}
