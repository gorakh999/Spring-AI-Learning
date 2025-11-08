package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import reactor.core.publisher.Flux;

import java.util.List;

public interface ChatService {

    public String chatTemplate(String query);

    Flux<String> streamChat(String query);
}
