package com.ram.fintech.ledger;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class LedgerAccountRepositoryTest {
    @Test
    void persistsAndReadsLedgerAccount() {
        try (var context = new AnnotationConfigApplicationContext(LedgerJdbcConfiguration.class)) {
            var repository = context.getBean(LedgerAccountRepository.class);
            repository.createSchema();
            repository.save(new LedgerAccount("ACC-1", new BigDecimal("100.00"), "INR"));
            assertEquals(new BigDecimal("100.00"), repository.findById("ACC-1").orElseThrow().balance());
        }
    }
}
