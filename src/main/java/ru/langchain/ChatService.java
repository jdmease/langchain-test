package ru.langchain;

import dev.langchain4j.agent.tool.ToolSpecification;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.tool.ToolExecutionResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatModel chatModel;
    private final McpClient mcpClient;

    private List<ToolSpecification> toolSpecs;

    private List<ToolSpecification> getTools() {
        if (toolSpecs == null) {
            toolSpecs = mcpClient.listTools();
        }
        return toolSpecs;
    }

    public String doCall(String userRequest) {
        ChatResponse response = chatModel.chat(ChatRequest.builder()
                .messages(List.of(UserMessage.from(userRequest)))
                .build());
        return response.aiMessage().text();
    }

    public String doWeatherCall(String userRequest) {
        List<ChatMessage> messages = new ArrayList<>();
        messages.add(UserMessage.from(userRequest));

        ChatResponse response = chatModel.chat(ChatRequest.builder()
                .messages(messages)
                .toolSpecifications(getTools())
                .build());

        AiMessage aiMsg = response.aiMessage();
        messages.add(aiMsg);

        while (aiMsg.hasToolExecutionRequests()) {
            executeTools(aiMsg, messages);
            response = chatModel.chat(ChatRequest.builder().messages(messages).build());
            aiMsg = response.aiMessage();
            messages.add(aiMsg);
        }

        return aiMsg.text();
    }

    private void executeTools(AiMessage aiMsg, List<ChatMessage> messages) {
        aiMsg.toolExecutionRequests().stream()
                .map(mcpClient::executeTool)
                .map(ToolExecutionResult::resultText)
                .map(text -> UserMessage.from("Результат: " + text))
                .forEach(messages::add);
    }
}
