package com.example.promptingllm;

import com.example.promptingllm.config.OpenAIClientProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(OpenAIClientProperties.class)
public class App {
  public static void main(String[] args) {
    SpringApplication.run(App.class, args);
  }
}