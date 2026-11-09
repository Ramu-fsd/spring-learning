package com.ram.fintech.integration.router;


import org.springframework.context.annotation.*;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.messaging.MessageChannel;
@Configuration
public class SettlementChannels {
    @Bean public MessageChannel settlementInputChannel() { return new DirectChannel(); }
    @Bean public MessageChannel domesticSettlementChannel() { return new DirectChannel(); }
    @Bean public MessageChannel internationalSettlementChannel() { return new DirectChannel(); }
}
