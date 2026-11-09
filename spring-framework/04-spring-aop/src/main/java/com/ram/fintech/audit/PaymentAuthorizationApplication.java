package com.ram.fintech.audit;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

public class PaymentAuthorizationApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AuditConfiguration.class)) {
            context.getBean(PaymentAuthorizationService.class).authorize("PAY-9001");
        }
    }
}

@Configuration
@ComponentScan(basePackageClasses = PaymentAuthorizationService.class)
@EnableAspectJAutoProxy
class AuditConfiguration {}

@Aspect
@Component
class AuthorizationAuditAspect {
    @Around("execution(* com.ram.fintech.audit.PaymentAuthorizationService.authorize(..))")
    Object audit(ProceedingJoinPoint joinPoint) throws Throwable {
        long startedAt = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsedMicros = (System.nanoTime() - startedAt) / 1_000;
            System.out.println("AUDIT operation=" + joinPoint.getSignature().getName()
                    + " elapsedMicros=" + elapsedMicros);
        }
    }
}

@Service
class PaymentAuthorizationService {
    String authorize(String paymentId) {
        if (paymentId == null || paymentId.isBlank()) throw new IllegalArgumentException("paymentId is required");
        System.out.println("Authorized payment " + paymentId);
        return "AUTHORIZED";
    }
}
