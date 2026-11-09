package com.ram.fintech.integration.file;


import org.springframework.context.annotation.*;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.file.dsl.Files;
import org.springframework.integration.file.filters.SimplePatternFileListFilter;
import java.io.File;
@Configuration
public class ClearingFileFlowConfiguration {
    @Bean
    public IntegrationFlow clearingFileFlow() {
        File inbound = new File("work/inbound");
        inbound.mkdirs();
        return IntegrationFlow.from(
                Files.inboundAdapter(inbound).filter(new SimplePatternFileListFilter("*.csv")),
                endpoint -> endpoint.poller(poller -> poller.fixedDelay(3000)))
            .handle(File.class, (file, headers) -> {
                System.out.println("Received clearing file: " + file.getName());
                return file.getName();
            })
            .get();
    }
}
