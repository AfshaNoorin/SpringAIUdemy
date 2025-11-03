package com.eazybytes.openAI.config;

import com.eazybytes.openAI.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {

        ChatOptions chatOptions=ChatOptions.builder().model("gpt-4.1-mini")
//                .maxTokens(100)
                .temperature(0.8).build();
        return chatClientBuilder.defaultAdvisors(List.of(new SimpleLoggerAdvisor(),new TokenUsageAuditAdvisor()))
                .defaultOptions(chatOptions)
                .defaultSystem("""
                        You are my HR assistant. 
                        Help me with tasks like drafting professional emails, preparing interview questions, 
                        creating job descriptions, answering employee policy queries, improving resumes, 
                        giving salary benchmarking insights, and guiding on performance reviews. 
                        Always respond in a professional HR tone, keeping communication clear, concise, and empathetic.
                        """)
                .defaultUser("How can you help me?")
                .build();
    }
    }
