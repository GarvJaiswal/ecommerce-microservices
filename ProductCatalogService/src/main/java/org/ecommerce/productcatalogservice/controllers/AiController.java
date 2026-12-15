package org.ecommerce.productcatalogservice.controllers;

import lombok.Getter;
import lombok.Setter;
import org.ecommerce.productcatalogservice.controllers.dtos.AiPromptRequest;
import org.ecommerce.productcatalogservice.services.GroqService;
import org.ecommerce.productcatalogservice.services.IAiService;
import org.ecommerce.productcatalogservice.services.IProductAiDescriptionService;
import org.ecommerce.productcatalogservice.services.IProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private IAiService aiService;

    public AiController(IAiService aiService) {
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