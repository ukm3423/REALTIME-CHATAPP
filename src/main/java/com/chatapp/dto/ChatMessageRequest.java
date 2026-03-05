package com.chatapp.dto;

import lombok.Data;

@Data
public class ChatMessageRequest {
    private String sender;
    private String receiver;
    private String content;
}