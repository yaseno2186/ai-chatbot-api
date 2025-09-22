package com.yaseno2186.aichatbot.ai_chatbot_api;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

@Entity
@Data
public class ChatModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Value("${openai.api.key}")
    private String apiKey;

    private String userMessage;
    @Lob
    private String botResponse;
    private LocalDateTime timestamp = LocalDateTime.now();
}
