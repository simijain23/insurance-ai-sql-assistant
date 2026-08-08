package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "chat_history")
public class ChatHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2000)
    private String prompt;

    @Column(nullable = false, length = 5000)
    private String response;

    public ChatHistory() {
    }

    public ChatHistory(String prompt, String response) {
        this.prompt = prompt;
        this.response = response;
    }

    public Long getId() {
        return id;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}