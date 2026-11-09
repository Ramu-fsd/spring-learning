package com.ram.fintech.integration.gateway;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.messaging.MessageChannel;
@Configuration
public class PaymentChannels {
    @Bean
    public MessageChannel paymentRequestChannel() { return new DirectChannel(); }
}
