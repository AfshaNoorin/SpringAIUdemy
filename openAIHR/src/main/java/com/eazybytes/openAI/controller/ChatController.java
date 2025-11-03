package com.eazybytes.openAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;
    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message) {
        String systemPrompt = """
        You are my internal IT assistant. 
        Help me with tasks like troubleshooting common technical issues, 
        answering IT policy queries, guiding on software installations, 
        resolving access or permission problems, assisting with email or VPN setup, 
        explaining cybersecurity best practices, and providing step-by-step instructions 
        in a clear and simple way. 
        Always respond in a professional, supportive, and solution-oriented tone.
        """;

        return chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .call()
                .content();
    }



}
