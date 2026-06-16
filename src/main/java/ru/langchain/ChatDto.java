package ru.langchain;

public record ChatDto(
        String userRequest,
        Long userId
) {
}
