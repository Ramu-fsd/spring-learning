package com.ram.fintech.settlement;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

public class SettlementEventApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(SettlementEventConfiguration.class)) {
            context.getBean(SettlementService.class).complete("SET-7781");
        }
    }
}

@Configuration
@ComponentScan(basePackageClasses = SettlementService.class)
class SettlementEventConfiguration {}

record SettlementCompletedEvent(String settlementId) {}

@Service
class SettlementService {
    private final ApplicationEventPublisher publisher;

    SettlementService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    void complete(String settlementId) {
        System.out.println("Settlement completed: " + settlementId);
        publisher.publishEvent(new SettlementCompletedEvent(settlementId));
    }
}

@Component
class SettlementNotificationListener {
    @EventListener
    void onSettlementCompleted(SettlementCompletedEvent event) {
        System.out.println("Notification queued for " + event.settlementId());
    }
}
