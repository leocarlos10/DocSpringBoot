package com.example.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.ai.ollama.api.OllamaChatOptions;
// import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;




@RestController 
@RequestMapping ("/chats")
public class ChatController {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/System-prompt-v1.st")
    private Resource systemPrompt;

   
    public ChatController(ChatModel chatModel) {
        this.chatClient = ChatClient.builder(chatModel)
            .defaultAdvisors(new BasicAdvisor())
            .build();
    }
    
    @GetMapping
    public Flux<String> chat() {
        /* return chatClient.prompt()
        .system("Eres un asistente util")
        .user("hola que tal estas ?")
        .call()
        .content(); */

        return chatClient.prompt()
            .system(systemPrompt)
            .user(u -> u
                .text("dame 5 datos curiosos sobre star wars")
            )
            .stream().content();


    }
    
}
