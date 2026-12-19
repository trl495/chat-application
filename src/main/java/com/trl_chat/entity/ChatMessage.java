package com.trl_chat.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String senderUsername;

    @Column(nullable = false)
    private String recipientUsername;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String type; 

    private String fileUrl;  
    private String fileName;  

    private LocalDateTime timestamp = LocalDateTime.now();

    public ChatMessage() {}

    public Long getId() {
    	
    	return id;
    	
    	}
    public void setId(Long id) {
    	          this.id = id;
    	          }
    public String getSenderUsername() {
    	
    	return senderUsername;
    	}
    public void setSenderUsername(String senderUsername) { 
    	
    	this.senderUsername = senderUsername; 
    	
    	}
    public String getRecipientUsername() {
    	
    	return recipientUsername; 
    	
    	}
    public void setRecipientUsername(String recipientUsername) { 
    	
    	this.recipientUsername = recipientUsername;
    	
    	}
    public String getContent() 
        { 
    	return content;
    	}
    public void setContent(String content) 
       { 
    	this.content = content;
    	
        }
    public String getType()
       { 
    	return type;
    	}
    public void setType(String type)
    {
    	this.type = type;
    	
    }
    public String getFileUrl() 
       { 
    	return fileUrl; 
    	}
    public void setFileUrl(String fileUrl) 
    {
    	
    	this.fileUrl = fileUrl;
    	}
    public String getFileName()
      { 
    	return fileName;
    	}
    public void setFileName(String fileName)
      { 
    	this.fileName = fileName;
    	}
    public LocalDateTime getTimestamp()
       { 
    	return timestamp;
    	}
    public void setTimestamp(LocalDateTime timestamp) 
    { 
    	this.timestamp = timestamp;
    	
    }
}