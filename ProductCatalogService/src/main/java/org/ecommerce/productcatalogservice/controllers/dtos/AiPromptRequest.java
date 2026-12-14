package org.ecommerce.productcatalogservice.controllers.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AiPromptRequest {

    private String prompt;

    public AiPromptRequest(String prompt) {
        this.prompt = prompt;
    }
}