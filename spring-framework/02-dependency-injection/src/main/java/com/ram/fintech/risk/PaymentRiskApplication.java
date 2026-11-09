package com.ram.fintech.risk;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

public class PaymentRiskApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(RiskConfiguration.class)) {
            var assessment = context.getBean(PaymentRiskAssessment.class);
            System.out.println(assessment.assess(new Payment("PAY-204", new BigDecimal("8200.00"), "INR")));
        }
    }
}

@Configuration
@ComponentScan(basePackageClasses = PaymentRiskAssessment.class)
class RiskConfiguration {}

record Payment(String paymentId, BigDecimal amount, String currency) {}

interface RiskPolicy {
    String evaluate(Payment payment);
}

@Component
class ThresholdRiskPolicy implements RiskPolicy {
    @Override
    public String evaluate(Payment payment) {
        return payment.amount().compareTo(new BigDecimal("10000.00")) > 0 ? "REVIEW" : "LOW";
    }
}

@Service
class PaymentRiskAssessment {
    private final RiskPolicy riskPolicy;

    PaymentRiskAssessment(RiskPolicy riskPolicy) {
        this.riskPolicy = riskPolicy;
    }

    String assess(Payment payment) {
        return payment.paymentId() + " risk=" + riskPolicy.evaluate(payment);
    }
}
