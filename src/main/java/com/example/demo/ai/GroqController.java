package com.example.demo.ai;

import com.example.demo.dto.ChatRequest;
import com.example.demo.dto.ChatResponse;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.demo.entity.ChatHistory;
import java.util.List;


@RestController
@RequestMapping("/ai")
public class GroqController {

    private final GroqService groqService;

    public GroqController(GroqService groqService) {
        this.groqService = groqService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String answer = groqService.askGroq(request.getPrompt());
        return new ChatResponse(answer);
    }

    @GetMapping("/history")
    public List<ChatHistory> getHistory() {
        return groqService.getChatHistory();
    }
    @PostMapping("/ask")
    public String ask(@RequestBody ChatRequest request) {

        return groqService.askGroq(request.getPrompt());

    }
    
    
}