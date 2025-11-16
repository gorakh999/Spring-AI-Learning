package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService{

    private Logger logger = LoggerFactory.getLogger(ChatServiceImpl.class);

    private ChatClient chatClient;

    @Value("classpath:prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:prompts/system-message.st")
    private Resource systemMessage;

    public ChatServiceImpl(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @Autowired
    private VectorStore vectorStore;

    @Override
    public String chatTemplate(String query, String userId) {

        // load data from vector database
        // similar result user query
//        SearchRequest searchRequest = SearchRequest.builder()
//                .topK(3)
//                .similarityThreshold(0.6)
//                .query(query)
//                .build();
//
//        List<Document> similarDocs = vectorStore.similaritySearch(searchRequest);
//
//        List<String> documentList = similarDocs.stream().map(Document::getText).toList();
//
//        String contextData = String.join(", ", documentList);
//
//        logger.info("Context Data: {}", contextData);

        var advisor = RetrievalAugmentationAdvisor.builder()
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .similarityThreshold(0.5)
                        .topK(3)
                        .vectorStore(vectorStore)
                        .build())
                .build();

        return this.chatClient
                .prompt()
//                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .advisors(advisor)
//                .system(system -> system.text(systemMessage).param("documents", contextData))
                .user(user -> user.text(userMessage).param("query", query))
                .call()
                .content();
    }

    @Override
    public Flux<String> streamChat(String query) {
        return this.chatClient
                .prompt()
                .system(system -> system.text(systemMessage))
                .user(user -> user.text(userMessage).param("concept", query))
                .stream()
                .content();
    }

    @Override
    public void saveData(List<String> dataList) {
        List<Document> documentLists = dataList.stream().map(Document::new).toList();

        vectorStore.add(documentLists);
    }


}
