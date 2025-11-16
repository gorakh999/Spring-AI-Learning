package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import reactor.core.publisher.Flux;

import java.util.List;

public interface ChatService {

    String chatTemplate(String query, String userId);

    Flux<String> streamChat(String query);

    void saveData(List<String> dataList);
}
