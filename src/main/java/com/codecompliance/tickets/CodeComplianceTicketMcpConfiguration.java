package com.codecompliance.tickets;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CodeComplianceTicketMcpConfiguration {

    @Bean
    public ToolCallbackProvider codeComplianceTicketToolCallbackProvider(CodeComplianceTicketMcpTools ticketMcpTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(ticketMcpTools)
                .build();
    }
}
