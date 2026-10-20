package com.example.springai.advisor;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.annotation.Nullable;

@RestController 
@RequestMapping ("/chats")
public class ChatController_ChatMemory {
    
    private final ChatClient chatClient;

    /*
       el ChatMemoryRepository chatMemoryRepository = new InMemoryChatMemoryRepository();

       es para guardar la memoria de chat en la memoria ram, si queremos guardar esta memoria en una base de datos
       para eso hay diferentes tipos de advisors,
       para este debemos instalar la dependencia correspondiente por ejemplo existe 
       
       - JdbcChatMemoryRepository para guardar en una base de datos relacional
       - ademas toca inyectarle el objeto jdbcTemplate para que pueda hacer la conexion a la base de datos
        y asi con las demas conexiones 
    
    */
    public ChatController_ChatMemory(ChatModel chatmodel) {

        ChatMemoryRepository chatMemoryRepository = new InMemoryChatMemoryRepository();

        ChatMemory chatMemory = MessageWindowChatMemory.builder()
        .chatMemoryRepository(chatMemoryRepository)
        .maxMessages(20)
        .build();

        this.chatClient = ChatClient.builder(chatmodel)
        .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
        .build();
    }

    @GetMapping
    public @Nullable String chat(@RequestBody String userMessage){
        return chatClient.prompt()
                // le indicamos a que conversacion pertenece esta peticion, en este caso la conversacion con id 1
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, 1))
                .user(u -> u
                    .text(userMessage)
                )
                .call()
                .content();
    }
    
    
}
