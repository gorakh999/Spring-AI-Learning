package com.gorakhcodes.service;

import com.gorakhcodes.tool.SimpleDateTimeTool;
import com.gorakhcodes.tool.WeatherTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    private Logger logger = LoggerFactory.getLogger(ChatServiceImpl.class);

    private ChatClient chatClient;

    private WeatherTool weatherTool;

    public ChatServiceImpl(ChatClient chatClient, WeatherTool weatherTool){
        this.chatClient = chatClient;
        this.weatherTool = weatherTool;
    }

    @Override
    public String chat(String userQuery) {

        // Actual call to llm
        return this.chatClient
                .prompt()
                .tools(new SimpleDateTimeTool(), weatherTool)
                .user(userQuery)
                .call()
                .content();
    }




}
