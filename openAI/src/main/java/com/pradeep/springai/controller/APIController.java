package com.pradeep.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class APIController {

    @Autowired
    @Qualifier("createOpenAIModel")
    private ChatClient openAichatClient;

    @Autowired
    @Qualifier("createOlamaModel")
    private ChatClient olamaAichatClient;

    @GetMapping("/openapi")
    public String getFromOpenAPI(@RequestParam("command") String command){
        return openAichatClient.prompt(command).call().content();
    }
    @GetMapping("/olama")
    public String getFromOlama(@RequestParam("command") String command){
        return olamaAichatClient.prompt(command).call().content();
    }
}
