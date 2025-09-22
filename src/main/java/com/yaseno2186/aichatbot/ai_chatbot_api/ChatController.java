package com.yaseno2186.aichatbot.ai_chatbot_api;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Endpoint 1: Send a message to the bot
    @PostMapping
    public ResponseEntity<?> chat(@RequestBody String userMessage) {
        try {
            String botResponse = chatService.getAIResponse(userMessage);
            return ResponseEntity.ok(botResponse); // HTTP 200
        } catch (IOException e) {
            // Network/API issue
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("{\"error\":\"AI service unavailable\"}");
        } catch (IllegalArgumentException e) {
            // Invalid input
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\":\"Invalid user message\"}");
        } catch (Exception e) {
            // Catch-all for unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\":\"Something went wrong\"}");
        }
    }

    // Endpoint 2: Retrieve chat history
    @GetMapping("/history")
    public List<ChatModel> getHistory() {
        return chatService.getHistory();  // service fetches data from DB
    }


}
