package com.example.blogApplication.service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AISuggestionService {

    @Value("${gemini.api.key}")
    private String apiKey;
// Option 2: Gemini 3 Flash Preview
private static final String GEMINI_API_URL = 
    "https://generativelanguage.googleapis.com/v1beta/models/gemini-3-flash-preview:generateContent?key=";
    private final RestTemplate restTemplate;

    public AISuggestionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String suggestContent(String topic) {
        try {
            String url = GEMINI_API_URL + apiKey;

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String prompt = """
                You are a professional blog writer.
                Write a complete blog post about: "%s"
                
                Format:
                Title: [catchy title]
                Introduction: [2-3 engaging lines]
                Main Content: [3-4 sections with headings]
                Conclusion: [Summary + call to action]
                
                Make it informative and easy to read.
                """.formatted(topic);

            Map<String, Object> body = Map.of(
                "contents", List.of(
                    Map.of("parts", List.of(
                        Map.of("text", prompt)
                    ))
                )
            );

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

            return parseGeminiResponse(response.getBody());

        } catch (org.springframework.web.client.HttpClientErrorException.TooManyRequests e) {
            throw new RuntimeException("API Quota exceeded. Please wait 60 seconds.");
        } catch (Exception e) {
            System.err.println("Gemini Error: " + e.getMessage());
            throw new RuntimeException("AI Service Error: " + e.getMessage());
        }
    }

    private String parseGeminiResponse(Map responseBody) {
        try {
            if (responseBody != null && responseBody.containsKey("candidates")) {
                List<Map> candidates = (List<Map>) responseBody.get("candidates");
                if (!candidates.isEmpty()) {
                    Map firstCandidate = candidates.get(0);
                    Map contentMap = (Map) firstCandidate.get("content");
                    List<Map> parts = (List<Map>) contentMap.get("parts");
                    return (String) parts.get(0).get("text");
                }
            }
        } catch (Exception e) {
            System.err.println("Parsing error: " + e.getMessage());
        }
        return "No content generated.";
    }
}