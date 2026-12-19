package com.trl_chat.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.trl_chat.dto.ChatMessageRequest;
import com.trl_chat.dto.TypingRequest;
import com.trl_chat.entity.ChatMessage;
import com.trl_chat.repository.ChatMessageRepository;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private ChatMessageRepository messageRepository;

    
    @MessageMapping("/chat.send")
    public void sendMessage(@Payload ChatMessageRequest request, Principal principal) {
        ChatMessage message = new ChatMessage();
        message.setSenderUsername(principal.getName()); 
        message.setRecipientUsername(request.getRecipientUsername());
        message.setContent(request.getContent());
        message.setType("CHAT");
        message.setTimestamp(LocalDateTime.now());

        ChatMessage saved = messageRepository.save(message); // PostgreSQL la save

       
        messagingTemplate.convertAndSendToUser(request.getRecipientUsername(), "/queue/messages", saved);
        
        messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/messages", saved);
    }

    // ⌨️ Typing indicator 
    @MessageMapping("/chat.typing")
    public void sendTyping(@Payload TypingRequest request, Principal principal) {
        request.setUsername(principal.getName());
        messagingTemplate.convertAndSendToUser(request.getRecipientUsername(), "/queue/typing", request);
    }
}