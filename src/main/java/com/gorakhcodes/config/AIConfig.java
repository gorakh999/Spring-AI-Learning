package com.gorakhcodes.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.List;

@Configuration
public class AIConfig {

    private Logger logger = LoggerFactory.getLogger(AIConfig.class);

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){

        return builder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultOptions(OpenAiChatOptions.builder()
                        .model("gpt-4o-mini")
                        .temperature(0.3)
                        .maxTokens(400)
                        .build())
                .build();
    }

    @Bean
    public RestClient restClient(){
        return RestClient.builder()
                .baseUrl("http://api.weatherapi.com/v1")
                .build();
    }
}
