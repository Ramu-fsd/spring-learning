package com.ram.fintech.production.async;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.CompletableFuture;
import java.util.Map;

@RestController
@RequestMapping("/api/payment-jobs")
public class AsyncController {
    private final PaymentJobService service;
    public AsyncController(PaymentJobService service) { this.service = service; }

    @PostMapping("/{reference}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CompletableFuture<Map<String, String>> submit(@PathVariable String reference) {
        return service.process(reference).thenApply(result -> Map.of("result", result));
    }
}
