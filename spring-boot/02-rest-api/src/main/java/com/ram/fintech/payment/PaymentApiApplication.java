package com.ram.fintech.payment;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
public class PaymentApiApplication { public static void main(String[] args) { SpringApplication.run(PaymentApiApplication.class,args); } }
record CreatePaymentRequest(@NotBlank String debtorAccount,@NotBlank String creditorAccount,
 @DecimalMin("0.01") BigDecimal amount,@Pattern(regexp="[A-Z]{3}") String currency) {}
record PaymentResponse(String paymentId,String status,BigDecimal amount,String currency) {}
@RestController @RequestMapping("/api/payments")
class PaymentController {
 private final PaymentService service;
 PaymentController(PaymentService service){this.service=service;}
 @PostMapping ResponseEntity<PaymentResponse> create(@Valid @RequestBody CreatePaymentRequest r){
  return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));
 }
 @GetMapping("/{id}") PaymentResponse get(@PathVariable String id){return service.get(id);}
}
@org.springframework.stereotype.Service
class PaymentService {
 private final Map<String,PaymentResponse> data=new ConcurrentHashMap<>();
 PaymentResponse create(CreatePaymentRequest r){
  String id="PAY-"+UUID.randomUUID();
  var response=new PaymentResponse(id,"ACCEPTED",r.amount(),r.currency()); data.put(id,response); return response;
 }
 PaymentResponse get(String id){var p=data.get(id); if(p==null) throw new PaymentMissingException(id); return p;}
}
class PaymentMissingException extends RuntimeException { PaymentMissingException(String id){super("Payment not found: "+id);} }
@RestControllerAdvice
class ApiErrors {
 @ExceptionHandler(PaymentMissingException.class) ResponseEntity<Map<String,String>> missing(PaymentMissingException e){
  return ResponseEntity.status(404).body(Map.of("error",e.getMessage()));
 }
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<Map<String,String>> invalid(){
  return ResponseEntity.badRequest().body(Map.of("error","Request validation failed"));
 }
}
