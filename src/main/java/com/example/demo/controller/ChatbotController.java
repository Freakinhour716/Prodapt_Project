// src/main/java/com/example/demo/controller/ChatbotController.java
package com.example.demo.controller;

import com.example.demo.service.ChatbotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chatbot")
//@CrossOrigin(origins = "*")
public class ChatbotController {

    @Autowired
    private ChatbotService chatbotService;

    @PostMapping("/query")
    public Map<String, String> handleQuery(@RequestBody Map<String, String> request) {
        String query = request.get("query");
        String response = chatbotService.generateResponse(query);
        return Map.of("response", response);
    }
}
