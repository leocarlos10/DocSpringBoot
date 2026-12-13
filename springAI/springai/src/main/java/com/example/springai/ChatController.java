package com.example.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.ai.ollama.api.OllamaChatOptions;
// import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;




@RestController 
@RequestMapping ("/chats")
public class ChatController {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/System-prompt-v1.st")
    private Resource systemPrompt;


   /* 
    Regla importante: a diferencia de ChatMemory (que usaba "default" si olvidabas el ID), en Session Memory pasar .advisors(SessionAdvisors.session(sessionId)) es obligatorio en cada petición. Si lo omites, lanza una excepción para evitar mezclar historiales entre usuarios.

    GET /chats/memoria?sessionId=usuario-1&mensaje=Me llamo Carlos
    GET /chats/memoria?sessionId=usuario-1&mensaje=¿Cómo me llamo?   → "Te llamas Carlos"
    GET /chats/memoria?sessionId=usuario-2&mensaje=¿Cómo me llamo?   → No lo sabe (otra sesión)

   */
    public ChatController(ChatModel chatModel, SessionService sessionService) {
        this.chatClient = ChatClient.builder(chatModel)
            .defaultAdvisors(
                SessionAdvisors.builder(sessionService).build()
            )
            .build();
    }
    
    @GetMapping
    public Flux<String> chat(
        @RequestParam(defaultValue = "usuario-1") String sessionId, 
        @RequestParam String mensaje) {
        return chatClient.prompt()
            .system(systemPrompt)
            .user(mensaje)
            // con esto identifica la sesión y guarda el historial de cada usuario por separado
            .advisors(SessionAdvisors.session(sessionId))
            .stream().content();


    }
    
}
