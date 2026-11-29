package com.example.AiHelpDesk.config;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
    @Bean
    public ChatMemory chatMemory(ChatMemoryRepository repository) {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(repository)
                .maxMessages(6)
                .build();
    }

    @Bean("openChat")
    public ChatClient getOpen(OpenAiChatModel openAiChatModel, ChatMemory chatMemory) {
        MessageChatMemoryAdvisor advisor =
                MessageChatMemoryAdvisor.builder(chatMemory)
                        .build();
        return ChatClient.builder(openAiChatModel)
                .defaultAdvisors(advisor)
                .build();
    }

    @Bean("googleChat")
    public ChatClient getGoogle(GoogleGenAiChatModel googleGenAiChatModel ,  ChatMemory chatMemory) {
        MessageChatMemoryAdvisor advisor = MessageChatMemoryAdvisor.builder(chatMemory).build();

        return ChatClient.builder(googleGenAiChatModel)
                .defaultAdvisors(advisor)
                .build();
    }

}
