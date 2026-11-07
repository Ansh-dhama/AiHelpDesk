package com.example.AiHelpDesk.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiServiceImpl implements AiService {

   private ChatClient chatClient;

   public AiServiceImpl(@Qualifier("googleChat") ChatClient chatClient) {
       this.chatClient = chatClient;
   }

    @Override
    public Flux<String> chat(String query) {

       return chatClient.prompt()
               .user(query)
               .stream()
               .content();
    }
}
