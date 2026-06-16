package ru.langchain;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "langchain4j")
public record LangchainProperties(
        Ollama ollama,
        MCP mcp
) {
    public record Ollama(
            ChatModel chatModel
    ) {
        public record ChatModel(
                String baseUrl,
                String modelName
        ) {

        }
    }

    public record MCP(
            String url,
            String apiKey
    ) {

    }
}
