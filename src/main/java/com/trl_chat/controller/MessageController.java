package com.trl_chat.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trl_chat.entity.ChatMessage;
import com.trl_chat.repository.ChatMessageRepository;
import com.trl_chat.service.PresenceService;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private ChatMessageRepository messageRepository;

 
    @GetMapping("/history/{withUser}")
    public ResponseEntity<List<ChatMessage>> getHistory(@PathVariable String withUser, Principal principal) {
        return ResponseEntity.ok(messageRepository.findConversation(principal.getName(), withUser));
    }
    
    @Autowired
    private PresenceService presenceService;


    @GetMapping("/api/users/online")
    public ResponseEntity<Set<String>> getOnlineUsers() {
        return ResponseEntity.ok(presenceService.getOnlineUsers());
    }
    
 
    @DeleteMapping("/history/{withUser}")
    public ResponseEntity<Map<String, String>> clearHistory(@PathVariable String withUser, Principal principal) {
        messageRepository.deleteConversation(principal.getName(), withUser);
        return ResponseEntity.ok(Map.of("message", "Conversation cleared!"));
    }
}