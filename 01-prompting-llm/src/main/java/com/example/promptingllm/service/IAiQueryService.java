package com.example.promptingllm.service;

import com.example.promptingllm.rest.dto.PromptResponse;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;

public interface IAiQueryService {

  PromptResponse chat(@MemoryId String conversationId, @UserMessage String message);
}
