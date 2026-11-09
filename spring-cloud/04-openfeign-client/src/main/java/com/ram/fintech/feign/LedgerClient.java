package com.ram.fintech.feign;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "ledger-api", url = "${ledger.api.url:http://localhost:8090}")
public interface LedgerClient {
    @GetMapping("/api/ledger/accounts/{accountId}")
    Map<String, Object> getAccount(@PathVariable("accountId") String accountId);
}
