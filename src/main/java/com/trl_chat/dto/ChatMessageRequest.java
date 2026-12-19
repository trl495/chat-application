package com.trl_chat.dto;

public class ChatMessageRequest {
    private String recipientUsername;
    private String content;

    public String getRecipientUsername() { return recipientUsername; }
    public void setRecipientUsername(String recipientUsername) { this.recipientUsername = recipientUsername; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}