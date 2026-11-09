package com.ram.fintech.clearing;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.*;
import org.springframework.validation.annotation.Validated;
import java.time.Duration;

@SpringBootApplication @EnableConfigurationProperties(ClearingProperties.class)
public class ClearingServiceApplication {
 public static void main(String[] args){SpringApplication.run(ClearingServiceApplication.class,args);}
 @org.springframework.context.annotation.Bean ApplicationRunner show(ClearingProperties p){
  return args -> System.out.println("Clearing endpoint configured: "+p.endpoint());
 }
}
@Validated @ConfigurationProperties(prefix="clearing")
record ClearingProperties(@NotBlank String endpoint, Duration timeout) {}
