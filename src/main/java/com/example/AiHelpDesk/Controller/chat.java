package com.example.AiHelpDesk.Controller;


import com.example.AiHelpDesk.Entity.Order;
import com.example.AiHelpDesk.Service.AiService;
import com.example.AiHelpDesk.Service.LoadData;
import com.example.AiHelpDesk.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class chat {

    @Autowired
    private AiService aiService;

    @Autowired
    private LoadData loadData;

    @Value("classpath:company.pdf")
    private Resource companyData;
    @Autowired
    private OrderService orderService;
    /**
     * Streaming chat endpoint - returns Server-Sent Events for real-time AI responses.
     */
    @PostMapping(value = "/chat", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chat(@RequestBody(required = false) String query,
                             @RequestParam(value = "userId") String userId) {
        return aiService.chat(query, userId);
    }

    /**
     * Load company knowledge base data into the vector store.
     */
    @PostMapping("/api/load-data")
    public ResponseEntity<String> loadCompanyData() {
        try {
            loadData.loadData(companyData);
            return ResponseEntity.ok("Company data loaded successfully into knowledge base.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Failed to load data: " + e.getMessage());
        }
    }
@PostMapping("/create-order")
public ResponseEntity<String> orderCreate(@RequestBody Order order){
    orderService.createOrder(order);
        return ResponseEntity.ok("Done");
}
    /**
     * Health check endpoint.
     */
    @GetMapping("/api/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
