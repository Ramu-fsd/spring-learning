package com.ram.fintech.screening;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

public class ScreeningReferenceApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(ScreeningConfiguration.class)) {
            System.out.println(context.getBean(ScreeningReferenceData.class).contains("ENTITY-42"));
        }
    }
}

@Configuration
class ScreeningConfiguration {
    @Bean
    ScreeningReferenceData screeningReferenceData() {
        return new ScreeningReferenceData();
    }
}

class ScreeningReferenceData implements InitializingBean, DisposableBean {
    private Set<String> blockedEntities;

    @Override
    public void afterPropertiesSet() {
        blockedEntities = Set.of("ENTITY-42", "ENTITY-77");
        System.out.println("Screening reference data initialized: " + blockedEntities.size() + " entries");
    }

    boolean contains(String entityId) {
        if (blockedEntities == null) throw new IllegalStateException("Reference data is not initialized");
        return blockedEntities.contains(entityId);
    }

    @Override
    public void destroy() {
        blockedEntities = Set.of();
        System.out.println("Screening reference data released");
    }
}
