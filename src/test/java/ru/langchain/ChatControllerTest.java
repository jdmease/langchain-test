package ru.langchain;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ChatController.class)
class ChatControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    ChatService chatService;

    @Test
    void call_returnsServiceResponse() throws Exception {
        when(chatService.doCall("who are you?")).thenReturn("I am an AI");

        mockMvc.perform(post("/call")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"userRequest":"who are you?"}
                                """))
                .andExpect(status().isOk())
                .andExpect(content().string("I am an AI"));

        verify(chatService).doCall("who are you?");
    }

    @Test
    void weather_returnsServiceResponse() throws Exception {
        when(chatService.doWeatherCall("weather in Moscow")).thenReturn("Sunny, 25C");

        mockMvc.perform(post("/weather")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"userRequest":"weather in Moscow"}
                                """))
                .andExpect(status().isOk())
                .andExpect(content().string("Sunny, 25C"));

        verify(chatService).doWeatherCall("weather in Moscow");
    }
}
