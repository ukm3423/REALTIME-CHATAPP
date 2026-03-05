package com.chatapp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ChatMessageResponse {
    private String sender;
    private String content;
    private LocalDateTime timestamp;
}