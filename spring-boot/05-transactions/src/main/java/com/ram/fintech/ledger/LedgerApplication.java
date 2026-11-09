package com.ram.fintech.ledger;
import jakarta.persistence.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@SpringBootApplication public class LedgerApplication {
 public static void main(String[] args){SpringApplication.run(LedgerApplication.class,args);}
 @Bean CommandLineRunner seed(AccountRepository r){return args -> {
  if(r.findById("ACC-A").isEmpty())r.save(new LedgerAccount("ACC-A",new BigDecimal("1000.00")));
  if(r.findById("ACC-B").isEmpty())r.save(new LedgerAccount("ACC-B",new BigDecimal("500.00")));
 };}
}
@Entity @Table(name="ledger_account")
class LedgerAccount {
 @Id private String accountId;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal balance;
 protected LedgerAccount(){}
 LedgerAccount(String id,BigDecimal b){accountId=id;balance=b;}
 String getAccountId(){return accountId;} BigDecimal getBalance(){return balance;}
 void debit(BigDecimal a){if(balance.compareTo(a)<0)throw new IllegalStateException("Insufficient funds");balance=balance.subtract(a);}
 void credit(BigDecimal a){balance=balance.add(a);}
}
interface AccountRepository extends JpaRepository<LedgerAccount,String>{}
@Service class LedgerTransferService {
 private final AccountRepository repo; LedgerTransferService(AccountRepository repo){this.repo=repo;}
 @Transactional void transfer(String fromId,String toId,BigDecimal amount){
  if(amount==null||amount.signum()<=0)throw new IllegalArgumentException("Amount must be positive");
  var from=repo.findById(fromId).orElseThrow(()->new IllegalArgumentException("Source missing"));
  var to=repo.findById(toId).orElseThrow(()->new IllegalArgumentException("Destination missing"));
  from.debit(amount);to.credit(amount);
 }
}
