package com.craft.springaidemo.controller;

import com.craft.springaidemo.service.AiChatService;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiChatController {

    private final AiChatService aiChatService;
    private final ChatModel chatModel;

    public AiChatController(AiChatService aiChatService, ChatModel chatModel) {
        this.aiChatService = aiChatService;
        this.chatModel = chatModel;
    }

    // Uses ChatClient (through the service): GET /api/ai/chat?message=...
    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return aiChatService.ask(message);
    }

    // Same thing with a JSON body: POST /api/ai/chat  {"message": "..."}
    @PostMapping("/chat")
    public String chatPost(@RequestBody ChatRequest request) {
        return aiChatService.ask(request.message());
    }

    // Uses the lower-level ChatModel directly: GET /api/ai/chat-model?message=...
    @GetMapping("/chat-model")
    public String chatWithModel(@RequestParam String message) {
        return chatModel.call(message);
    }

    // Shows which ChatModel implementation Spring injected
    @GetMapping("/model")
    public String modelInfo() {
        return "ChatModel implementation: " + chatModel.getClass().getName();
    }

    public record ChatRequest(String message) {
    }
}