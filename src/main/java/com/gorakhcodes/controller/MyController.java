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

    @Autowired
    private ChatService chatService;

    @GetMapping("/")
    public String home() {
        return "Welcome to AI Project";
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q,
        @RequestHeader("userId") String userId){

        return ResponseEntity.ok(chatService.chatTemplate(q, userId));
    }

    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> streamChat(@RequestParam(value = "q", required = true) String q){

        return ResponseEntity.ok(chatService.streamChat(q));
    }
}
