package com.gorakhcodes.controller;

import com.gorakhcodes.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class MyController {

    private ChatService chatService;

    public MyController(ChatService chatService){
        this.chatService = chatService;
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to AI Project";
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q") String userQuery){

        return ResponseEntity.ok(chatService.getResponse(userQuery));
    }

}
