package com.trl_chat.dto;


public class TypingRequest {
    private String recipientUsername;
    private boolean typing;
    private String username; 

    public String getRecipientUsername() { return recipientUsername; }
    public void setRecipientUsername(String recipientUsername) { this.recipientUsername = recipientUsername; }
    public boolean isTyping() { return typing; }
    public void setTyping(boolean typing) { this.typing = typing; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}