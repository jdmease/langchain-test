package ru.langchain;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "langchain4j")
public record LangchainProperties(
        Ollama ollama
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
}
