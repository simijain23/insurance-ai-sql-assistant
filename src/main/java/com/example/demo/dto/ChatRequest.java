package com.example.demo.dto;
import jakarta.validation.constraints.NotBlank;

public class ChatRequest {

	@NotBlank(message = "Prompt cannot be empty")
	private String prompt;
    public ChatRequest() {
    }

    public ChatRequest(String prompt) {
        this.prompt = prompt;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }
   
}