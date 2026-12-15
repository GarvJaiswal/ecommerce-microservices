package org.ecommerce.productcatalogservice.controllers;

import org.ecommerce.productcatalogservice.controllers.dtos.AiPromptRequest;
import org.ecommerce.productcatalogservice.services.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/ask")
    public String askAi(@RequestBody AiPromptRequest request) {
        //Aiprompt request is in the form, this is what the client sends
//        {
//            "prompt": "Suggest a description for a laptop"
//        }
        return aiService.generateResponse(request.getPrompt());
    }

}