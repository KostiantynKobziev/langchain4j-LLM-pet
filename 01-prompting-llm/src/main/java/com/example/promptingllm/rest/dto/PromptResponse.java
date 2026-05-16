package com.example.promptingllm.rest.dto;

public record PromptResponse(String response, Sentiment sentiment) {

  public static enum Sentiment {
    POSITIVE,
    NEGATIVE,
    NEUTRAL
  }
}
