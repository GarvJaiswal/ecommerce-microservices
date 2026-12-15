package org.ecommerce.productcatalogservice.services;


import org.ecommerce.productcatalogservice.controllers.dtos.GroqChatRequestDto;
import org.ecommerce.productcatalogservice.controllers.dtos.GroqChatResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GroqService implements IAiService {

    private RestTemplate restTemplate;

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.api.model}")
    private String model;

    public GroqService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public String generateResponse(String prompt) {
        /*
        * What are HttpHeaders and HttpEntity?
        Imagine you're sending a letter.
        - Request body: The actual letter (your prompt).
        - Headers: Information about the letter (authentication, content type).
        - HttpEntity: The complete package containing both the letter and its information.
        * */
        // 1. Create headers
        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        /*This tells Groq two things:
        1. I'm sending JSON data.
        2. Here's my API key to authenticate my request.
        */

        // 2. Create request body
        GroqChatRequestDto request = new GroqChatRequestDto(
                model,
                List.of(
                        new GroqChatRequestDto.Message("user", prompt)
                )
        );

        // 3. Combine request body and headers
        HttpEntity<GroqChatRequestDto> entity =
                new HttpEntity<>(request, headers);

        //We combine them because Groq needs both.

        // 4. Call Groq API
        ResponseEntity<GroqChatResponseDto> responseEntity =
                restTemplate.postForEntity(
                        apiUrl,
                        entity,
                        GroqChatResponseDto.class
                );

        // 5. Extract response
        GroqChatResponseDto response = responseEntity.getBody();

        if (response == null ||
                response.getChoices() == null ||
                response.getChoices().isEmpty() ||
                response.getChoices().get(0).getMessage() == null) {
            throw new RuntimeException("No response received from Groq");
        }

        return response.getChoices()
                .get(0)
                .getMessage()
                .getContent();
    }
}
