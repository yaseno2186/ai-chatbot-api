package com.yaseno2186.aichatbot.ai_chatbot_api;

import java.util.List;

import okhttp3.*;
import org.springframework.stereotype.Service;

@Service
public class ChatService {


    private final ChatModelRepository repository;
    private final GroqApiProperties groqProperties;

    public ChatService(ChatModelRepository repository, GroqApiProperties groqProperties) {
        this.repository = repository;
        this.groqProperties = groqProperties;
    }
    public String getAIResponse(String userMessage) throws Exception {
        // Call AI API
        String botResponse = callAI(userMessage);

        // Save to DB
        ChatModel message = new ChatModel();
        message.setUserMessage(userMessage);
        message.setBotResponse(botResponse);
        repository.save(message);

        return botResponse;
    }

    private String callAI(String userMessage) throws Exception {
        OkHttpClient client = new OkHttpClient();

        String json = "{ \"model\": \"deepseek-r1-distill-llama-70b\", \"messages\": [{\"role\": \"user\", \"content\": \"" + userMessage + "\"}]}";

        RequestBody body = RequestBody.create(json, MediaType.get("application/json"));

        Request request = new Request.Builder()
                .url(groqProperties.getUrl())
                .header("Authorization", "Bearer " + groqProperties.getKey())
                .post(body)
                .build();

        try (Response response = client.newCall(request)
                .execute()) {
            return response.body()
                    .string();
        }
    }

    public List<ChatModel> getHistory() {
        return repository.findAll();
    }
}
