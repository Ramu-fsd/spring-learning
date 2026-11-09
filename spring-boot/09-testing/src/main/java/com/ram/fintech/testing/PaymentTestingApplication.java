package com.ram.fintech.testing;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication public class PaymentTestingApplication {
 public static void main(String[] args){SpringApplication.run(PaymentTestingApplication.class,args);}
}
record PaymentStatus(String paymentId,String status){}
@RestController @RequestMapping("/api/payment-status")
class PaymentStatusController {
 @GetMapping("/{id}") PaymentStatus get(@PathVariable String id){return new PaymentStatus(id,"PROCESSING");}
}
