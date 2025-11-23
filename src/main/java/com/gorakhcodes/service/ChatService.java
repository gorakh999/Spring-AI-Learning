package com.gorakhcodes.service;

import com.gorakhcodes.entity.Tut;
import reactor.core.publisher.Flux;

import java.util.List;

public interface ChatService {

    String getResponse(String userQuery);

    void saveData(List<String> dataList);
}
