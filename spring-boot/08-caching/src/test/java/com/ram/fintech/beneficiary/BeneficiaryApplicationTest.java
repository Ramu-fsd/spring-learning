package com.ram.fintech.beneficiary;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest class BeneficiaryApplicationTest {
 @Autowired BeneficiaryService service;
 @Test void readsSeededBeneficiary(){assertEquals("Sample Beneficiary",service.find("BEN-1001").displayName());}
}
