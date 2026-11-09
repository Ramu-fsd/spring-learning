package com.ram.fintech.integration.errors;


import org.springframework.context.annotation.*;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.messaging.MessageChannel;
@Configuration
public class PaymentChannelConfiguration {
    @Bean public MessageChannel riskyPaymentChannel() { return new DirectChannel(); }
}
