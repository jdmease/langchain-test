package ru.langchain;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.http.StreamableHttpMcpTransport;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Configuration
@RequiredArgsConstructor
public class ChatModelConfiguration {

    private final LangchainProperties langchainProperties;

    @Bean
    ChatModel chatModel() {
        return OllamaChatModel.builder()
                .baseUrl(langchainProperties.ollama().chatModel().baseUrl())
                .modelName(langchainProperties.ollama().chatModel().modelName())
                .logRequests(true)
                .logResponses(true)
                .build();
    }

    @Bean
    McpToolProvider mcpToolProvider(McpClient mcpClient) {
        return McpToolProvider.builder()
                .mcpClients(mcpClient)
                .build();
    }

    @Bean
    McpClient mcpClient() {
        StreamableHttpMcpTransport transport = new StreamableHttpMcpTransport.Builder()
                .customHeaders(Map.of(AUTHORIZATION, langchainProperties.mcp().apiKey()))
                .url(langchainProperties.mcp().url())
                .logRequests(true)
                .logResponses(true)
                .build();
        return DefaultMcpClient.builder()
                .transport(transport)
                .build();
    }
}
