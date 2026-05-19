package com.codecompliance.tickets;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

class CodeComplianceTicketMcpServerTest {
    private static final String MCP_SERVER_BASE_URL = "http://localhost:8082";

    @Test
    void shouldExposeCodeComplianceTicketToolsOverMcp() {
        try (McpSyncClient client = createMcpClient(MCP_SERVER_BASE_URL)) {
            var tools = client.listTools();

            assertThat(tools.tools())
                    .anyMatch(tool -> tool.name().equals("create_code_compliance_ticket"));
        }
    }

    private McpSyncClient createMcpClient(String baseUrl) {
        var transport = HttpClientStreamableHttpTransport.builder(baseUrl)
                .endpoint("/mcp")
                .build();

        McpSyncClient client = McpClient.sync(transport)
                .requestTimeout(Duration.ofSeconds(10))
                .initializationTimeout(Duration.ofSeconds(10))
                .build();
        client.initialize();
        return client;
    }
}
