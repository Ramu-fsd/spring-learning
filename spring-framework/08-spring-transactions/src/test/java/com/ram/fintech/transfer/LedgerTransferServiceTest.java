package com.ram.fintech.transfer;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class LedgerTransferServiceTest {
    @Test
    void rollsBackDebitWhenDestinationDoesNotExist() {
        try (var context = new AnnotationConfigApplicationContext(TransferConfiguration.class)) {
            var service = context.getBean(LedgerTransferService.class);
            service.createSchemaAndSeed();
            assertThrows(IllegalStateException.class,
                    () -> service.transfer("ACC-A", "MISSING", new BigDecimal("100.00")));
            assertEquals(new BigDecimal("1000.00"), service.balance("ACC-A"));
        }
    }
}
