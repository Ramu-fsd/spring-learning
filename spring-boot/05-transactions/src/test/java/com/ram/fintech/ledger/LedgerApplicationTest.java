package com.ram.fintech.ledger;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest class LedgerTransferServiceTest {
 @Autowired LedgerTransferService service; @Autowired AccountRepository repo;
 @Test void rejectsMissingDestinationWithoutChangingSource(){
  repo.save(new LedgerAccount("TEST-SOURCE",new BigDecimal("100.00")));
  assertThrows(IllegalArgumentException.class,()->service.transfer("TEST-SOURCE","MISSING",new BigDecimal("10.00")));
  assertEquals(new BigDecimal("100.00"),repo.findById("TEST-SOURCE").orElseThrow().getBalance());
 }
}
