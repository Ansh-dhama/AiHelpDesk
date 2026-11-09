package com.example.AiHelpDesk.Controller;


import com.example.AiHelpDesk.Service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.io.IOException;

@RestController
public class chat {

    @Autowired
    private AiService aiService;

    @PostMapping("/chat")
    public ResponseEntity<Flux<String>> chat(@RequestBody(required = false) String query, @RequestParam(value = "userId") String userId) {
        return ResponseEntity.ok(aiService.chat(query, userId));
    }

}
