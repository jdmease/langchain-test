package ru.langchain;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
}
