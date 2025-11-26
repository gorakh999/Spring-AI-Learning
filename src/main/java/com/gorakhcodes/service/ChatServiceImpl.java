package com.gorakhcodes.service;

import com.gorakhcodes.tool.SimpleDateTimeTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    private Logger logger = LoggerFactory.getLogger(ChatServiceImpl.class);

    private ChatClient chatClient;

    @Value("${app.weather.api-key}")
    private String weatherApiKey;

    public ChatServiceImpl(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @Override
    public String chat(String userQuery) {

        // Actual call to llm
        return this.chatClient
                .prompt()
                .tools(new SimpleDateTimeTool())
                .user(userQuery)
                .call()
                .content();
    }




}
