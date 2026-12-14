package org.ecommerce.productcatalogservice.controllers.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/* groq accepts request in this format
{
    "model": "llama-3.3-70b-versatile",
    "messages": [
        {
            "role": "user",
            "content": "Suggest a laptop description"
        }
    ]
}

*/


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GroqChatRequestDto {

    private String model;
    private List<Message> messages;
//    @NoArgsConstructor
//    public GroqChatRequestDto() {
//    }
//@AllArgsConstructor
//
//    public GroqChatRequestDto(String model, List<Message> messages) {
//        this.model = model;
//        this.messages = messages;
//    }
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor

    public static class Message {

        private String role;
        private String content;

    }
}