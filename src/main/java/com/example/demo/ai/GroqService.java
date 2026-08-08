package com.example.demo.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Map;
import com.example.demo.entity.ChatHistory;
import com.example.demo.repository.ChatHistoryRepository;
import com.example.demo.service.SqlQueryService;

@Service
public class GroqService {
	private static final Logger logger =
	        LoggerFactory.getLogger(GroqService.class);

    @Value("${groq.api.key}")
    private String apiKey;
    private final ChatHistoryRepository chatHistoryRepository;
    private final RestTemplate restTemplate;
    private final SqlQueryService sqlQueryService;

    private static final String GROQ_URL =
            "https://api.groq.com/openai/v1/chat/completions";

    
    public GroqService(RestTemplate restTemplate,
            ChatHistoryRepository chatHistoryRepository,
            SqlQueryService sqlQueryService) {

this.restTemplate = restTemplate;
this.chatHistoryRepository = chatHistoryRepository;
this.sqlQueryService = sqlQueryService;
} 
    public List<ChatHistory> getChatHistory() {
        return chatHistoryRepository.findAll();
    }
    public String askGroq(String prompt) {

        logger.info("Sending request to Groq with prompt: {}", prompt);

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> requestBody = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content",
                                """
                                You are a MySQL SQL query generator.

                              Database: insurance_ai

Table: policy

Columns:
POLICY_ID
CUSTOMER_ID
premium
status
policy_type

Rules:
- Generate only MySQL SELECT query.
- Use only the above columns.
- Do not create new columns.
- No explanation.
- No markdown.

User Question:
                                """ + prompt
                        )
                )
        );

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                GROQ_URL,
                entity,
                String.class
        );

        try {
            String json = response.getBody();

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(json);

            String answer = root.path("choices")
                    .get(0)
                    .path("message")
                    .path("content")
                    .asText();
            List<Map<String,Object>> result =
                    sqlQueryService.executeQuery(answer);

            String finalAnswer = result.toString();

            logger.info("Response received successfully from Groq");

            
            ChatHistory history =
                    new ChatHistory(prompt, finalAnswer);

            chatHistoryRepository.save(history);

            return finalAnswer;

        } catch (Exception e) {
            logger.error("Error while parsing Groq response", e);
            throw new RuntimeException("Error parsing Groq response", e);
        }
        
    }
    public List<ChatHistory> getChatHistory1() {
        return chatHistoryRepository.findAll();
    }
    
    
    
}