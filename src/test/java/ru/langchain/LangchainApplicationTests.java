package ru.langchain;

import dev.langchain4j.mcp.client.McpClient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class LangchainApplicationTests {

    @MockitoBean
    McpClient mcpClient;

    @Test
    void contextLoads() {
    }

}
