package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

    @Value("classpath:prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:prompts/system-message.st")
    private Resource systemMessage;

    public ChatServiceImpl(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @Override
    public String chat(String query) {

        Prompt prompt1 = new Prompt(query);
        // modify this prompt to include system instructions if needed
        String queryStr = "As an expert in coding and programming. Always write program in java. Now reply for this question: {query}";

        String content = chatClient
                .prompt()
                .user(u -> u.text(queryStr).param("query", query))
                .call()
                .content();

        return content;
    }

    @Override
    public String chatTemplate(){

//        var systemPromptTemplate = SystemPromptTemplate.builder()
//                .template("You are a helpful coding assistant. You are an expert in coding")
//                .build();
//
//        var systemMessage = systemPromptTemplate.createMessage();
//
//        var userPromptTemplate = PromptTemplate.builder()
//                .template("What is {techName1}? tell me also about {techName2}")
//                .build();
//
//        var userMessage = userPromptTemplate.createMessage(Map.of(
//                "techName1", "Spring",
//                "techName2", "Spring MVC"
//        ));
//
//        var prompt = new Prompt(systemMessage, userMessage);

//        return this.chatClient.prompt(prompt).call().content();


        return this.chatClient
                .prompt()
                .system(system -> system.text(systemMessage))
                .user(user -> user.text(userMessage).param("concept", "spring AOC"))
                .call()
                .content();
    }

}
