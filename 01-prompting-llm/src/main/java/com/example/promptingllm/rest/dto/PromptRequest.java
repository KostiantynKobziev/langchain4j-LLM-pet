package com.example.promptingllm.rest.dto;

public record PromptRequest(String prompt, Double temperature, Integer maxTokens) {
};