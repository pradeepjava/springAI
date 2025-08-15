package com.pradeep.springai.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfig {
    @Bean(name="createOpenAIModel")
    public ChatClient createOpenAIModel(OpenAiChatModel chatModel){
       return ChatClient.create(chatModel);
    }
    @Bean(name="createOlamaModel")
    public ChatClient createOlamaModel(OllamaChatModel chatModel){
        return ChatClient.builder(chatModel).build();
    }
}
