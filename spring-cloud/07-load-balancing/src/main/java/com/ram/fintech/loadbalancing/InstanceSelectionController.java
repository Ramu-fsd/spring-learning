package com.ram.fintech.loadbalancing;


import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class InstanceSelectionController {
    private final LoadBalancerClient loadBalancerClient;

    public InstanceSelectionController(LoadBalancerClient loadBalancerClient) {
        this.loadBalancerClient = loadBalancerClient;
    }

    @GetMapping("/api/instances/ledger")
    public Map<String, String> chooseLedgerInstance() {
        ServiceInstance instance = loadBalancerClient.choose("ledger-service");
        if (instance == null) {
            return Map.of("status", "NO_INSTANCE_AVAILABLE");
        }
        return Map.of("serviceId", instance.getServiceId(),
                "host", instance.getHost(),
                "port", String.valueOf(instance.getPort()));
    }
}
