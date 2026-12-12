package com.example.springai;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.AdvisorChain;
import org.springframework.ai.chat.client.advisor.api.BaseAdvisor;

/* 
    ChatClientRequest - representa la solicitud de chat que se enviará al modelo de chat. Contiene información como el mensaje del usuario, el prompt del sistema y otras configuraciones relacionadas con la conversación.

    ChatClientResponse - representa la respuesta del modelo de chat a la solicitud enviada. Contiene información como el mensaje generado por el modelo, metadatos y cualquier otra información relevante relacionada con la respuesta.
*/

public class BasicAdvisor implements BaseAdvisor {

    @Override
    public int getOrder() {
      return 0;
    }

    @Override
    public ChatClientRequest before(ChatClientRequest Request, AdvisorChain advisorChain) {
        // Aquí puedes modificar la solicitud de chat antes de que se envíe al modelo. Por ejemplo, puedes agregar un mensaje del sistema, cambiar el tono de la conversación o aplicar otras configuraciones según tus necesidades.
        // 
         var promptModficado = Request.prompt().augmentSystemMessage("Eres un profesional y respondes con respeto"); 
       return Request.mutate().prompt(promptModficado)
       .build();
    }

    @Override
    public ChatClientResponse after(ChatClientResponse chatClientResponse, AdvisorChain advisorChain) {
       return chatClientResponse;
    }

    
}
