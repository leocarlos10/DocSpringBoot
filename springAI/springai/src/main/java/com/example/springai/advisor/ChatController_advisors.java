package com.example.springai.advisor;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Nullable;

@RestController 
@RequestMapping ("/chats")
public class ChatController_advisors {

    private final ChatClient chatClient;

    public ChatController_advisors(ChatModel chatmodel) {
        this.chatClient = ChatClient.builder(chatmodel)
        .defaultAdvisors(new BasicAdvisor())
        .build();
    }

    @GetMapping
    public @Nullable String chat(){
        return chatClient.prompt()
                .user(u -> u
                    .text("hola que tal ?")
                )
                .call()
                .content();
    }

    
}
