package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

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

        String template = "What is {techname}? tell me also about {techName2}";
        PromptTemplate strTemplate = PromptTemplate.builder().template(template).build();

        String renderedMsg = strTemplate.render(Map.of(
                "techname", "Spring",
                "techName2", "spring exception"
        ));

        Prompt prompt = new Prompt(renderedMsg);

        return this.chatClient.prompt(prompt).call().content();
    }

}
