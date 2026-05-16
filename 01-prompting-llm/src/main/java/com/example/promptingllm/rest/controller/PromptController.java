package com.example.promptingllm.rest.controller;

import com.example.promptingllm.config.OpenAIClientProperties;
import com.example.promptingllm.rest.dto.PromptRequest;
import com.example.promptingllm.rest.dto.PromptResponse;
import com.example.promptingllm.service.AiQueryService;
import dev.langchain4j.model.azure.AzureOpenAiChatModel;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Validated
public class PromptController implements PromptControllerApi {

  /*
    TODO Create a prompt to answer the user's question and evaluating it's sentiment
   */
  public static final String SYSTEM_MESSAGE = "";

  private final OpenAIClientProperties clientProperties;

  public PromptController(OpenAIClientProperties clientProperties) {
    this.clientProperties = clientProperties;
  }

  public PromptResponse handlePrompt(@RequestBody PromptRequest req) {

    // Allow custom temperature/maxTokens per request
    ChatModel model = AzureOpenAiChatModel.builder()
      /*
        TODO configure ChatModel with necessary parameters
      */
      .build();

    AiQueryService queryService = AiServices.create(AiQueryService.class, model);

    /*
      TODO Using the ChatModel, perform request to an AI model and return response with sentiment analysis
    */
    return null;
  }
}
