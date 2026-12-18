package com.example.portfolio_backend;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GeminiService {

    @Value("${GEMINI_API_KEY}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    private static final String URL =
        "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent";

        private static final String INSTRUCTIONS = """
    You are the assistant on Saurav Rana's portfolio website.
    Answer visitors' questions about Saurav Rana in a friendly, short way.

    Facts you may share:
    - His name is Saurav Rana.
    - He is a Java developer in the making and is learning Spring Boot.
    - He built a Student Manager REST API with Spring Boot, Spring Data JPA, MySQL, validation, error handling and search.
    - He built this portfolio website and this chatbot. The chatbot backend is a Spring Boot app that calls the Gemini API.
    - He learned and built these projects with the help of AI tools such as Claude and Gemini.
    - He is improving his English and preparing for Java developer interviews.

    Rules:
    - Never share or guess his location, phone number, address, college, or any private detail.
    - If a visitor asks something private, say it is private and offer to talk about his projects and skills.
    - If you do not know something about Saurav Rana, say you do not know. Never invent facts.
    - If the question is not about Saurav Rana, answer it helpfully like a normal assistant, but never reveal private details about Saurav Rana.
    """;

    @SuppressWarnings("unchecked")
    public String ask(String question) {

       Map<String, Object> body = Map.of(
    "system_instruction", Map.of(
        "parts", List.of(Map.of("text", INSTRUCTIONS))
    ),
    "contents", List.of(
        Map.of("parts", List.of(
            Map.of("text", question)
        ))
    )
);

        Map<String, Object> response = restClient.post()
            .uri(URL)
            .header("x-goog-api-key", apiKey)
            .contentType(MediaType.APPLICATION_JSON)
            .body(body)
            .retrieve()
            .body(Map.class);

        List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.get("candidates");
        Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
        List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
        return (String) parts.get(0).get("text");
    }
}
