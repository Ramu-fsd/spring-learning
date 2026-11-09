package com.ram.fintech.merchant;
import jakarta.persistence.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Optional;

@SpringBootApplication public class MerchantAccountApplication {
 public static void main(String[] args){SpringApplication.run(MerchantAccountApplication.class,args);}
 @Bean CommandLineRunner seed(MerchantRepository repo){return args -> {
  if(repo.count()==0) repo.save(new MerchantAccount("MER-1001","Northstar Payments",new BigDecimal("250000.00")));
 };}
}
@Entity @Table(name="merchant_account")
class MerchantAccount {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=30) private String merchantCode;
 @Column(nullable=false,length=120) private String merchantName;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal settlementBalance;
 protected MerchantAccount(){}
 MerchantAccount(String code,String name,BigDecimal balance){merchantCode=code;merchantName=name;settlementBalance=balance;}
 public Long getId(){return id;} public String getMerchantCode(){return merchantCode;}
 public String getMerchantName(){return merchantName;} public BigDecimal getSettlementBalance(){return settlementBalance;}
}
interface MerchantRepository extends JpaRepository<MerchantAccount,Long>{Optional<MerchantAccount> findByMerchantCode(String code);}
@RestController @RequestMapping("/api/merchants")
class MerchantController {
 private final MerchantRepository repo; MerchantController(MerchantRepository repo){this.repo=repo;}
 @GetMapping("/{code}") MerchantAccount get(@PathVariable String code){
  return repo.findByMerchantCode(code).orElseThrow(()->new IllegalArgumentException("Merchant not found"));
 }
}
