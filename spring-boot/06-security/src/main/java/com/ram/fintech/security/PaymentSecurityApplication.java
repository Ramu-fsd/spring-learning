package com.ram.fintech.security;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication public class PaymentSecurityApplication {
 public static void main(String[] args){SpringApplication.run(PaymentSecurityApplication.class,args);}
}
@Configuration class SecurityConfiguration {
 @Bean SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
  return http.csrf(csrf->csrf.disable())
   .authorizeHttpRequests(a->a.requestMatchers("/api/payments/status").hasAnyRole("OPS","ADMIN")
    .requestMatchers("/api/payments/admin").hasRole("ADMIN").anyRequest().authenticated())
   .httpBasic(Customizer.withDefaults()).build();
 }
 @Bean PasswordEncoder encoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService users(PasswordEncoder e){
  return new InMemoryUserDetailsManager(
   User.withUsername("ops-user").password(e.encode("local-only-change-me")).roles("OPS").build(),
   User.withUsername("admin-user").password(e.encode("local-only-change-me")).roles("OPS","ADMIN").build());
 }
}
@RestController @RequestMapping("/api/payments")
class PaymentOperationsController {
 @GetMapping("/status") String status(){return "Payment operations API available";}
 @GetMapping("/admin") String admin(){return "Restricted payment administration";}
}
