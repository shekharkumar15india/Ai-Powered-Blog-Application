package com.example.blogApplication.Controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.blogApplication.service.AISuggestionService;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private AISuggestionService aiSuggestionService;

    @PostMapping("/suggest")
    public ResponseEntity<Map<String, String>> suggest(@RequestBody Map<String, String> body) {
        String topic = body.get("topic");

        if (topic == null || topic.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Topic is required"));
        }

        try {
            String content = aiSuggestionService.suggestContent(topic.trim());
            return ResponseEntity.ok(Map.of("content", content));
        } catch (RuntimeException e) {
            // Check if it's a quota error
            if (e.getMessage().contains("Quota")) {
                return ResponseEntity.status(429).body(Map.of("error", "AI limit hit. 1 minute wait karein."));
            }
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}