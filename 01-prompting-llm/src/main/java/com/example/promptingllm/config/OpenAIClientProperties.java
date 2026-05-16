package com.example.promptingllm.config;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "azure.openai")
public record OpenAIClientProperties(@NotNull String apiKey, @NotNull String endpoint, @NotNull String deployment) {
}
