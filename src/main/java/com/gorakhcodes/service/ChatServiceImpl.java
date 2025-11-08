package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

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



//    @Override
//    public List<Tut> chat(String query) {
//
////        String prompt = "tell me about Virat Kohli?";
//
//        // call the llm for response
////        String content = chatClient
////                .prompt()
////                .user(prompt)
////                .system("As as expert in cricket")
////                .call()
////                .content();
//
////        String prompt = "tell me about Virat Kohli?";
//
//        Prompt prompt1 = new Prompt(query);
//
//        List<Tut> tutorials = chatClient
//                .prompt(prompt1)
//                .call()
//                .entity(new ParameterizedTypeReference<List<Tut>>() {
//                });
//
//
//        return tutorials;
//    }


}
