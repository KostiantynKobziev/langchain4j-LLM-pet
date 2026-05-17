package com.example.promptingllm.rest.controller;

import com.example.promptingllm.config.OpenAIClientProperties;
import com.example.promptingllm.rest.dto.PromptRequest;
import com.example.promptingllm.rest.dto.PromptResponse;
import com.example.promptingllm.service.AiQueryService;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.azure.AzureOpenAiChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.service.AiServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@Validated
public class PromptController implements PromptControllerApi {

  private static final Logger log = LoggerFactory.getLogger(PromptController.class);

  public static final String SYSTEM_MESSAGE = """
      You are a helpful and empathetic assistant.
      For every user message, respond in the following JSON format only — no markdown, no extra text:
      {
        "response": "<your helpful answer here>",
        "tone": "<POSITIVE | NEGATIVE | NEUTRAL>"
      }
      The "tone" field must classify the emotional tone of the USER'S message (not your reply).
      Use exactly one of: POSITIVE, NEGATIVE, NEUTRAL.
      """;

  private final OpenAIClientProperties clientproperties;
  private final ConcurrentHashMap<Object, ChatMemory> memoryStore = new ConcurrentHashMap<>();

  public PromptController(OpenAIClientProperties clientproperties) {
    this.clientproperties = clientproperties;
  }

  @Override
  public PromptResponse handlePrompt(@RequestBody PromptRequest req) {
    AzureOpenAiChatModel m = buildModel(req);

    AiQueryService queryService = AiServices.builder(AiQueryService.class)
        .chatModel(m)
        .systemMessageProvider(id -> SYSTEM_MESSAGE)
        .chatMemoryProvider(c ->
            memoryStore.computeIfAbsent(c,
                id -> MessageWindowChatMemory.withMaxMessages(20)))
        .build();

    log.info("Request — conversationId={} message='{}' temperature={} topP={} maxTokens={}",
        req.conversationId(), req.message(), req.temperature(), req.topP(), req.maxTokens());

    PromptResponse a = queryService.chat(req.conversationId(), req.message());

    // AiServices builds PromptResponse from JSON fields only — echo conversationId explicitly
    PromptResponse response = new PromptResponse(req.conversationId(), a.response(), a.tone());

    log.info("Response — conversationId={} tone={} response='{}'",
        response.conversationId(), response.tone(), response.response());

    return response;
  }

  private AzureOpenAiChatModel buildModel(PromptRequest req) {
    var builder = AzureOpenAiChatModel.builder()
        .apiKey(clientproperties.apiKey())
        .endpoint(clientproperties.endpoint())
        .deploymentName(clientproperties.deployment());

    if (req.topP() != null) {
      builder.topP(req.topP());
    } else if (req.temperature() != null) {
      builder.temperature(req.temperature());
    }

    if (req.maxTokens() != null) {
      builder.maxTokens(req.maxTokens());
    }

    builder.responseFormat(ResponseFormat.JSON);

    return builder.build();
  }
}
