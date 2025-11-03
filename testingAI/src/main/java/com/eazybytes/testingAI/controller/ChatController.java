package com.eazybytes.testingAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {


    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient=chatClientBuilder.defaultAdvisors(new SimpleLoggerAdvisor()).build();
    }
    @Value("classpath:/promptTemplates/systemPromptTemplate.st")
    private Resource promptTemplate;

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message){
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
    @GetMapping("/prompt-stuffing")
    public String promptStuffing(@RequestParam("message") String message) {

        return chatClient.prompt()
                .system(promptTemplate)
                .user(message)
                .call()
                .content();
    }
}
