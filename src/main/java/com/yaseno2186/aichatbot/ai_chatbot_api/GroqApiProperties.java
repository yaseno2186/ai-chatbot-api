package com.yaseno2186.aichatbot.ai_chatbot_api;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import lombok.Data;

    @Data
    @Component
    @ConfigurationProperties(prefix = "groq.api")
    public class GroqApiProperties {
        private String key;
        private String url;
    }

//    ### HOW TO SUBMIT THE AI KEY AND URL ###
//    -Type this
//    # Linux / macOS
//    export GROQ_API_KEY=(Paste the Key here)
//    export GROQ_API_URL=(PASTE THE URL HERE)
//
//      OR
//
//    # Windows (PowerShell)
//    setx GROQ_API_KEY "(Paste the Key here)"
//    setx GROQ_API_URL "(PASTE THE URL HERE)"

