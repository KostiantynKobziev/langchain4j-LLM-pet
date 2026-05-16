package com.example.promptingllm.service;

import com.example.promptingllm.rest.dto.PromptResponse;

public interface AiQueryService {

  PromptResponse chat(String text);
}
