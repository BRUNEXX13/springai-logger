package br.com.ss.ailogger.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);
    private final ChatClient chatClient;
    private final SimpleLoggerAdvisor simpleLoggerAdvisor;

    public ChatController(ChatClient.Builder builder, SimpleLoggerAdvisor simpleLoggerAdvisor) {
        this.chatClient = builder.build();
        this.simpleLoggerAdvisor = simpleLoggerAdvisor;
    }

    @GetMapping("/")
    public String index() {
        return chatClient.prompt()
                .user("Tell me a interesting fact about Java")
                .advisors(simpleLoggerAdvisor)
                .call()
                .content();
    }

    //Recovery Metadados
    @GetMapping("/test")
    public ChatResponse indexResponse() {
        return chatClient.prompt()
                .user("Tell me a interesting fact about Java")
                .call()
                .chatResponse();
    }
}
