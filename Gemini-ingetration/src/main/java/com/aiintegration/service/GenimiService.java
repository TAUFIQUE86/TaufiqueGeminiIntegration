package com.aiintegration.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux; // Import Flux

@Service
public class GenimiService {

    private final ChatClient chatClient;

    public GenimiService(ChatClient.Builder geminiChatClientBuilder) {
        this.chatClient = geminiChatClientBuilder.build();
    }

    // Change return type to Flux<String> for streaming
    public Flux<String> askStreaming(Prompt prompt) {
        return chatClient
                .prompt(prompt)
                .stream() // Change from .call() to .stream()
                .content();
    }
}