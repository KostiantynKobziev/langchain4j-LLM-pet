package com.example.promptingllm.rest.controller;

import com.example.promptingllm.rest.dto.PromptRequest;
import com.example.promptingllm.rest.dto.PromptResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/chat")
public interface PromptControllerApi {

  @PostMapping
  PromptResponse handlePrompt(@RequestBody PromptRequest req);
}
