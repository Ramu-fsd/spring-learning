package com.ram.fintech.boot;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest class PaymentServiceApplicationTest {
 @Autowired PaymentOperations operations;
 @Test void loadsContext() { assertEquals("Payment service initialized", operations.status()); }
}
