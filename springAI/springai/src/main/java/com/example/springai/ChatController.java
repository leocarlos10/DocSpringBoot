package com.example.springai;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Nullable;

@RestController 
@RequestMapping ("/chats")
public class ChatController {

    private final ChatClient chatClient;
    private final EmbeddingModel embeddingsModel;

    @Value("classpath:/prompts/System-prompt-v1.st")
    private Resource systemPrompt;


    public ChatController(ChatModel chatModel, EmbeddingModel embeddingsModel) {
        this.chatClient = ChatClient.builder(chatModel)
            .build();
        this.embeddingsModel = embeddingsModel;
    }
    
    @PostMapping
    public @Nullable EmbeddingResponse chat ( 
        @RequestParam String mensaje) {
        return  embeddingsModel.embedForResponse(List.of(mensaje));
    }
    
}
