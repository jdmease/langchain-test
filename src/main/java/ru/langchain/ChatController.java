package ru.langchain;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/call")
    ResponseEntity<String> callChat(
            @RequestBody ChatDto chatDto
    ) {
        return ResponseEntity.ok(chatService.doCall(chatDto.userRequest()));
    }

    @PostMapping("/weather")
    ResponseEntity<String> weatherChat(
            @RequestBody ChatDto chatDto
    ) {
        return ResponseEntity.ok(chatService.doWeatherCall(chatDto.userRequest()));
    }
}
