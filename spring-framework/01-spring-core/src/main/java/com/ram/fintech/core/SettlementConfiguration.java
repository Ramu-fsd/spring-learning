package com.ram.fintech.core;

import com.ram.fintech.core.SettlementRail;
import com.ram.fintech.core.SettlementRouter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
class SettlementConfiguration {
    @Bean
    SettlementRail domesticRail() {
        return new SettlementRail("DOMESTIC-ACH", new BigDecimal("50000.00"));
    }

    @Bean
    SettlementRail highValueRail() {
        return new SettlementRail("RTGS", new BigDecimal("100000000.00"));
    }

    @Bean
    SettlementRouter settlementRouter(List<SettlementRail> rails) {
        return new SettlementRouter(rails);
    }
}
