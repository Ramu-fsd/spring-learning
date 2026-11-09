package com.ram.fintech.testing;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class PaymentTestingApplicationTest {
 @Autowired MockMvc mvc;
 @Test void returnsPaymentStatus()throws Exception{
  mvc.perform(get("/api/payment-status/PAY-101")).andExpect(status().isOk())
   .andExpect(jsonPath("$.paymentId").value("PAY-101")).andExpect(jsonPath("$.status").value("PROCESSING"));
 }
}
