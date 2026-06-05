package com.microservice.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class ChatController {
    @MessageMapping("/chat.send") // Receives from: /app/chat.send
    @SendTo("/topic/public")      // Forwards to: /topic/public
    public Map<String, String> sendMessage(Map<String, String> message) {
        return message; // Spring converts this Map to JSON automatically
    }
}
