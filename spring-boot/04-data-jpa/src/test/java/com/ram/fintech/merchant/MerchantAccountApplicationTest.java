package com.ram.fintech.merchant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest class MerchantAccountApplicationTest {
 @Autowired MerchantRepository repo;
 @Test void savesMerchant(){repo.save(new MerchantAccount("MER-TEST","Test Merchant",new BigDecimal("10.00")));
  assertTrue(repo.findByMerchantCode("MER-TEST").isPresent());}
}
