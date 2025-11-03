package com.eazybytes.openAI.config;

import com.eazybytes.openAI.advisors.TokenUsageAuditAdvisor;
import com.eazybytes.openAI.rag.WebSearchDocumentRetriver;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.List;

@Configuration
public class WebSearchRAGChatClientConfig {

    @Bean("webSearchRAGChatClient")
    public ChatClient webSearchRAGChatClient(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory,
                                 RestClient.Builder restClientBuilder) {
        SimpleLoggerAdvisor simpleLoggerAdvisor = new SimpleLoggerAdvisor();
        Advisor tokenUsageAuditAdvisor = new TokenUsageAuditAdvisor();
        Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        var webSearchRAGAdvisor= RetrievalAugmentationAdvisor.builder().documentRetriever(WebSearchDocumentRetriver.builder()
                        .restClientBuilder(restClientBuilder).maxResults(5).build()).build();
        return chatClientBuilder.defaultAdvisors(List.of(simpleLoggerAdvisor,tokenUsageAuditAdvisor,memoryAdvisor,webSearchRAGAdvisor))
                .build();
    }
}
