package com.ram.fintech.mandate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

public class MandateValidationApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(MandateConfiguration.class)) {
            var validator = context.getBean(PaymentMandateValidator.class);
            System.out.println(validator.validate(new PaymentMandate("MAN-7001", "ACC-1001", true)));
        }
    }
}

@Configuration
class MandateConfiguration {
    @Bean
    PaymentMandateValidator paymentMandateValidator() {
        return new PaymentMandateValidator();
    }
}

record PaymentMandate(String mandateId, String accountId, boolean active) {}

class PaymentMandateValidator {
    boolean validate(PaymentMandate mandate) {
        return mandate != null
                && mandate.mandateId() != null && !mandate.mandateId().isBlank()
                && mandate.accountId() != null && !mandate.accountId().isBlank()
                && mandate.active();
    }
}
