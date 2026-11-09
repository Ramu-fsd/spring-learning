package com.ram.fintech.payment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class PaymentApiApplicationTest {
 @Autowired MockMvc mvc;
 @Test void rejectsInvalidPayload() throws Exception {
  mvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON)
   .content("{\"debtorAccount\":\"\",\"creditorAccount\":\"A2\",\"amount\":0,\"currency\":\"INR\"}"))
   .andExpect(status().isBadRequest());
 }
}
