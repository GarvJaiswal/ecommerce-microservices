package org.ecommerce.productcatalogservice.controllers.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
/*to receive groq response we have this formate
* {
    "choices": [
        {
            "message": {
                "role": "assistant",
                "content": "Spring Boot simplifies Java application development..."
            }
        }
    ]
}*/

@Getter
@Setter
@NoArgsConstructor

public class GroqChatResponseDto {

    private List<Choice> choices;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class Choice {

        private Message message;

//        public Choice() {
//        }

    }
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Message {
        private String content;

    }
}