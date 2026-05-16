# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Gradle multi-project build (`example-langchain4j-parent`) for an AI Engineer learning program. Each numbered module is a self-contained Spring Boot application demonstrating a different LangChain4j integration pattern. Modules are added progressively; only `01-prompting-llm` exists so far. Future modules (`02-rag`, `03-agents`, `04-mcp`) are documented in the root README but not yet included in `settings.gradle.kts`.

## Build Commands

All commands run from the repository root using the Gradle wrapper.

```bash
# Build all modules
./gradlew build

# Build without tests
./gradlew build -x test

# Build a single module
./gradlew :01-prompting-llm:build

# Clean rebuild
./gradlew clean build

# Run tests (all modules)
./gradlew test

# Run tests for a single module
./gradlew :01-prompting-llm:test

# Run Spring Boot app
./gradlew :01-prompting-llm:bootRun

# List all included subprojects
./gradlew projects
```

## Environment Variables (module 01)

Before running `01-prompting-llm`, export:

```bash
export AZURE_OPEN_AI_API_KEY=<your-dial-key>
export AZURE_OPEN_AI_ENDPOINT=<your-endpoint>
export AZURE_OPEN_AI_DEPLOYMENT_NAME=gpt-4o
```

The app uses EPAM DIAL as the Azure OpenAI proxy; VPN access may be required.

## Architecture

### Root build
- `settings.gradle.kts` — lists included subprojects
- `build.gradle.kts` — sets Java 21 toolchain, JUnit platform, and `-parameters` compiler flag for all subprojects
- Version catalog lives in `gradle/libs.versions.toml` (LangChain4j 1.11.0, Spring Boot 3.3.5)

### Module 01 — `01-prompting-llm`

A Spring Boot REST service. The key layers:

| Layer | Key class | Purpose |
|---|---|---|
| Config | `OpenAIClientProperties` | Binds `azure.openai.*` from `application.yml` via `@ConfigurationProperties` |
| Controller | `PromptController` | Builds an `AzureOpenAiChatModel` per request (temperature/maxTokens from body), wires it into `AiQueryService` via `AiServices.create()` |
| API contract | `PromptControllerApi` | Defines `POST /chat` endpoint interface |
| AI service | `AiQueryService` | LangChain4j `AiServices` interface — the `@SystemMessage` / `@UserMessage` annotations go here |
| DTOs | `PromptRequest` / `PromptResponse` | Records; `PromptResponse` contains a `Sentiment` enum (`POSITIVE`, `NEGATIVE`, `NEUTRAL`) |

**LangChain4j pattern used:** `AiServices.create(AiQueryService.class, model)` — the framework generates a proxy that calls the model and deserialises the response into the return type. Structured output (tone/sentiment) is returned as part of the `PromptResponse` record.

**What is still TODO in the scaffold:**
- `SYSTEM_MESSAGE` in `PromptController` — set the system prompt for tone classification + JSON format
- `AzureOpenAiChatModel.builder()` — add `apiKey`, `endpoint`, `deploymentName`, `temperature`, `maxTokens`
- `handlePrompt` return value — call `queryService.chat(req.prompt())` and return the result

## Adding a New Module

1. Create the module directory and `build.gradle.kts`.
2. Add `include("<module-name>")` to `settings.gradle.kts`.
3. The root `build.gradle.kts` automatically applies `java`, sets the toolchain, and configures JUnit for every subproject.
