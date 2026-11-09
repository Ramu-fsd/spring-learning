package com.ram.fintech.operations;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@SpringBootApplication public class PaymentOperationsApplication {
 public static void main(String[] args){SpringApplication.run(PaymentOperationsApplication.class,args);}
}
@Component class ClearingHealthIndicator implements HealthIndicator {
 @Override public Health health(){return Health.up().withDetail("clearingAdapter","SIMULATED").build();}
}
