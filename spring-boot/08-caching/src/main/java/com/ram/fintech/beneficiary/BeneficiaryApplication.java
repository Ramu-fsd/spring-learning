package com.ram.fintech.beneficiary;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication @EnableCaching
public class BeneficiaryApplication {
 public static void main(String[] args){SpringApplication.run(BeneficiaryApplication.class,args);}
}
record Beneficiary(String beneficiaryId,String displayName,String bankCode){}
@Service class BeneficiaryService {
 private final Map<String,Beneficiary> store=new ConcurrentHashMap<>();
 BeneficiaryService(){store.put("BEN-1001",new Beneficiary("BEN-1001","Sample Beneficiary","BANK0001"));}
 @Cacheable("beneficiaries") Beneficiary find(String id){
  System.out.println("Loading backing store: "+id);var b=store.get(id);
  if(b==null)throw new IllegalArgumentException("Beneficiary not found");return b;
 }
 @CacheEvict(value="beneficiaries",key="#b.beneficiaryId()")
 Beneficiary update(Beneficiary b){store.put(b.beneficiaryId(),b);return b;}
}
@RestController @RequestMapping("/api/beneficiaries")
class BeneficiaryController {
 private final BeneficiaryService service; BeneficiaryController(BeneficiaryService s){service=s;}
 @GetMapping("/{id}") Beneficiary get(@PathVariable String id){return service.find(id);}
 @PutMapping Beneficiary update(@RequestBody Beneficiary b){return service.update(b);}
}
