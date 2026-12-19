package com.trl_chat.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.trl_chat.entity.ChatMessage;
import com.trl_chat.repository.ChatMessageRepository;
import com.trl_chat.service.FileStorageService;

import java.security.Principal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private ChatMessageRepository messageRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("recipientUsername") String recipientUsername,
            Principal principal) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("{\"error\":\"File is empty!\"}");
        }

      
        String storedName = fileStorageService.store(file);

       
        ChatMessage message = new ChatMessage();
        message.setSenderUsername(principal.getName());
        message.setRecipientUsername(recipientUsername);
        message.setType("FILE");
        message.setContent("");
        message.setFileName(file.getOriginalFilename());
        message.setFileUrl("/files/" + storedName);
        message.setTimestamp(LocalDateTime.now());

        ChatMessage saved = messageRepository.save(message);

        // 3. WebSocket la real-time notification 
        messagingTemplate.convertAndSendToUser(recipientUsername, "/queue/messages", saved);
        messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/messages", saved);

        return ResponseEntity.ok(saved);
    }
}