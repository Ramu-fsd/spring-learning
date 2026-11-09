package com.ram.fintech.core;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;

public class SettlementRoutingApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(SettlementConfiguration.class)) {
            var router = context.getBean(SettlementRouter.class);
            System.out.println(router.route(new SettlementRequest("STL-1001", new BigDecimal("12500.00"))));
        }
    }
}

