package com.ram.fintech.boot;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@SpringBootApplication
public class PaymentServiceApplication {
 public static void main(String[] args) { SpringApplication.run(PaymentServiceApplication.class, args); }
 @Bean ApplicationRunner startup(PaymentOperations operations) {
  return args -> System.out.println(operations.status());
 }
}
@Service
class PaymentOperations { String status() { return "Payment service initialized"; } }
