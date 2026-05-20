package com.example.promptingllm.rest.dto;

public record PromptRequest(
    String conversationId,
    String message,
    Double temperature,
    Double topP,
    Integer maxTokens
) {};