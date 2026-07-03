package ru.langchain;

import dev.langchain4j.agent.tool.ToolExecutionRequest;
import dev.langchain4j.agent.tool.ToolSpecification;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.tool.ToolExecutionResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {

    @Mock
    ChatModel chatModel;

    @Mock
    McpClient mcpClient;

    @InjectMocks
    ChatService chatService;

    @Test
    void doCall_returnsModelResponseWithoutUsingMcp() {
        when(chatModel.chat(any(ChatRequest.class))).thenReturn(
                ChatResponse.builder().aiMessage(AiMessage.from("Hello")).build()
        );

        String response = chatService.doCall("who are you?");

        assertThat(response).isEqualTo("Hello");
        verify(mcpClient, never()).listTools();
        verify(mcpClient, never()).executeTool(any());
    }

    @Test
    void doWeatherCall_returnsModelResponseWhenNoToolsRequested() {
        ToolSpecification weatherTool = ToolSpecification.builder()
                .name("get_weather")
                .description("Get weather for a city")
                .build();
        when(mcpClient.listTools()).thenReturn(List.of(weatherTool));
        when(chatModel.chat(any(ChatRequest.class))).thenReturn(
                ChatResponse.builder().aiMessage(AiMessage.from("Sunny, 25C")).build()
        );

        String response = chatService.doWeatherCall("weather in Moscow");

        assertThat(response).isEqualTo("Sunny, 25C");
        verify(mcpClient).listTools();
        verify(mcpClient, never()).executeTool(any());
    }

    @Test
    void doWeatherCall_executesMcpToolsAndReturnsFinalResponse() {
        ToolSpecification weatherTool = ToolSpecification.builder()
                .name("get_weather")
                .description("Get weather for a city")
                .build();
        ToolExecutionRequest toolRequest = ToolExecutionRequest.builder()
                .id("1")
                .name("get_weather")
                .arguments("{\"city\":\"Moscow\"}")
                .build();

        when(mcpClient.listTools()).thenReturn(List.of(weatherTool));
        when(chatModel.chat(any(ChatRequest.class)))
                .thenReturn(ChatResponse.builder().aiMessage(AiMessage.from(toolRequest)).build())
                .thenReturn(ChatResponse.builder().aiMessage(AiMessage.from("Sunny, 25C")).build());
        when(mcpClient.executeTool(toolRequest)).thenReturn(
                ToolExecutionResult.builder().resultText("25C, sunny").build()
        );

        String response = chatService.doWeatherCall("weather in Moscow");

        assertThat(response).isEqualTo("Sunny, 25C");
        verify(mcpClient).listTools();
        verify(mcpClient).executeTool(toolRequest);
    }
}
