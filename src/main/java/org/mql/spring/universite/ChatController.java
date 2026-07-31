package org.mql.spring.universite;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ChatController {
 
    private final ChatService chatService;
 
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
 
    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        try {
        	 return chatService.chat(message);
        }
        catch (Exception e) {
            return "The AI service is temporarily unavailable because the API quota has been exceeded. Please try again in a few moments.";
        }
    }
}


