package com.example.promptingllm.rest.dto;

public record PromptResponse(String conversationId, String response, Tone tone) {

  public enum Tone {
    POSITIVE,
    NEGATIVE,
    NEUTRAL
  }
}
