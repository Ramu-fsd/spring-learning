package com.ram.fintech.config;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

public class ClearingConfigurationApplication {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext()) {
            context.getEnvironment().setActiveProfiles("local");
            context.register(ClearingConfiguration.class);
            context.refresh();
            System.out.println(context.getBean(ClearingEndpoint.class));
        }
    }
}

@Configuration
@PropertySource("classpath:clearing.properties")
class ClearingConfiguration {
    @Bean
    ClearingEndpoint clearingEndpoint(Environment environment) {
        return new ClearingEndpoint(
                environment.getRequiredProperty("clearing.endpoint"),
                environment.getProperty("clearing.timeout-ms", Integer.class, 3000));
    }
}

record ClearingEndpoint(String url, int timeoutMillis) {}
