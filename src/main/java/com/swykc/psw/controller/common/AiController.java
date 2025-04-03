package com.swykc.psw.controller.common;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping(value = "/api/v1/chat",produces = "text/html;charset=UTF-8")
@RequiredArgsConstructor
class AiController {

    // 智能对话的客户端
    @Autowired
    private ChatClient chatClient;

    @GetMapping("/chatClient")
    public Flux<String> chatClient(@RequestParam(value = "message") String message) {

        // prompt: 提示词
        Flux<String> output = chatClient.prompt()
                .user(message)
                .stream()
                .content();

        return output;
    }
}