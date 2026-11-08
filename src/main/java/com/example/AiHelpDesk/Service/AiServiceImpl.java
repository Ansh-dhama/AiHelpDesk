package com.example.AiHelpDesk.Service;

import com.example.AiHelpDesk.Tools.EmailTool;
import com.example.AiHelpDesk.Tools.TicketTool;
import com.openai.models.ChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiServiceImpl implements AiService {

   private ChatClient chatClient;
   private TicketTool ticketTool;
   private EmailTool emailTool;
   @Value("classpath:helpDesk.st")
   private Resource helpDeskPropmt;
   public AiServiceImpl(@Qualifier("openChat") ChatClient chatClient , TicketTool ticketTool, EmailTool emailTool) {
       this.chatClient = chatClient;
       this.ticketTool = ticketTool;
       this.emailTool = emailTool;
   }

    @Override
    public Flux<String> chat(String query , String userId) {

       return chatClient.prompt()
               .user(query)
               .tools(ticketTool, emailTool)
               .advisors(a-> a.param(ChatMemory.CONVERSATION_ID , userId))
               .system(helpDeskPropmt)
               .stream()
               .content();
    }
}
