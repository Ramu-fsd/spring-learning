package com.ram.fintech.production.async;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class PaymentJobService {
    @Async("paymentExecutor")
    public CompletableFuture<String> process(String reference) {
        // Synthetic work; replace with a real bounded I/O operation.
        return CompletableFuture.completedFuture("PROCESSED:" + reference);
    }
}
