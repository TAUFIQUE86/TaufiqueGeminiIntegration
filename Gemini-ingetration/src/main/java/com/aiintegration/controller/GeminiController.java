package com.aiintegration.controller;

/*


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController


public class GeminiController {

    private final ChatClient chatClient;

    // Injecting the ChatClient bean we fixed earlier
    public GeminiController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
, today is 16 jully, really 11 june
    @GetMapping("/chat")
    public String askChat(@RequestParam("prompt") String prompt) {
        // ⚠️ Defensive check: Ensure the prompt text isn't blank or empty strings
        if (prompt == null || prompt.trim().isEmpty()) {
            return "Please provide a valid prompt message.";
        }

        // Cleanest way to execute a prompt using the newer ChatClient api:
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}


 */

import com.aiintegration.service.GenimiService;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/chat")
public class GeminiController {

    private final GenimiService genimiService;

    public GeminiController(GenimiService genimiService) {
        this.genimiService = genimiService;
    }

    // Produces text/event-stream for live data transmission
    // http://localhost:9191/api/v1/chat/chat?prompt=today date
    @GetMapping(value = "/chat", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chat(@RequestParam("prompt") String prompt) {
        return genimiService.askStreaming(new Prompt(prompt));
    }



        @GetMapping("/test")
        public String test() {
            return "Railway is working!";
        }

}