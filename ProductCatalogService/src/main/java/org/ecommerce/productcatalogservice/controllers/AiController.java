package org.ecommerce.productcatalogservice.controllers;

import org.ecommerce.productcatalogservice.controllers.dtos.AiPromptRequest;
import org.ecommerce.productcatalogservice.services.GroqService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final GroqService groqService;

    public AiController(GroqService groqService) {
        this.groqService = groqService;
    }

    @PostMapping("/ask")
    public String askAi(@RequestBody AiPromptRequest request) {
        //Aiprompt request is in the form, this is what the client sends
//        {
//            "prompt": "Suggest a description for a laptop"
//        }
        return groqService.generateResponse(request.getPrompt());
    }

}