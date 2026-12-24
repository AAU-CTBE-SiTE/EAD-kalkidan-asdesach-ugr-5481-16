# Spring AI with Ollama

A Spring Boot application that talks to a local Ollama model through Spring AI.

## Run Ollama on its own (no Spring)

    ollama pull llama3.2:1b
    ollama run llama3.2:1b "In one sentence, what is Spring Boot?"

Ollama also exposes an HTTP API on http://localhost:11434 (for example POST /api/generate).

## Run the application

    mvn spring-boot:run

The server starts on port 8081. Ollama must be running.

## Endpoints

| Method | URL | Uses |
|---|---|---|
| GET | /api/ai/chat?message=... | ChatClient (through AiChatService) |
| POST | /api/ai/chat with {"message": "..."} | ChatClient (through AiChatService) |
| GET | /api/ai/chat-model?message=... | ChatModel directly |
| GET | /api/ai/model | shows the injected ChatModel class |

## Concepts

**ChatModel.** The core Spring AI interface for talking to a chat model. It takes a Prompt (messages and options) and returns a ChatResponse, and it has a convenience `call(String)`. It is provider-neutral: the same interface is implemented for Ollama, OpenAI, Anthropic and others, so application code does not depend on one vendor.

**OllamaChatModel.** The Ollama implementation of ChatModel. It uses an OllamaApi HTTP client to call the Ollama server at `spring.ai.ollama.base-url` and applies the configured model name and options. This is the bean the starter creates for us; we never write `new OllamaChatModel(...)`.

**ChatClient.** A higher-level fluent API built on top of a ChatModel: `chatClient.prompt().user(...).call().content()`. It adds default system prompts, advisors (such as chat memory), streaming and structured output. We get a `ChatClient.Builder` injected and build our ChatClient from it.

**Spring Boot auto-configuration.** `@SpringBootApplication` includes `@EnableAutoConfiguration`. Jars on the classpath list their auto-configuration classes in `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`, and each one is guarded by conditions such as `@ConditionalOnClass`, `@ConditionalOnProperty` and `@ConditionalOnMissingBean`. The Ollama starter's auto-configuration binds the `spring.ai.ollama.*` properties and registers the OllamaApi and OllamaChatModel beans. A separate ChatClient auto-configuration registers the ChatClient.Builder that wraps the ChatModel. That is why the service only needs a constructor parameter.

## Troubleshooting

- `ollama` is not recognized: open a new terminal after installing.
- Connection refused to localhost:11434: Ollama is not running (`ollama serve`).
- Model not found (404 from Ollama): run `ollama pull llama3.2:1b`.
- First request is slow: Ollama is loading the model into memory.