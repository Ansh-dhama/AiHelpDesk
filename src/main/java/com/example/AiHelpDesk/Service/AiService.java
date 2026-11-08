package com.example.AiHelpDesk.Service;

import reactor.core.publisher.Flux;

public interface AiService {
    Flux<String> chat(String query , String userId);

}
