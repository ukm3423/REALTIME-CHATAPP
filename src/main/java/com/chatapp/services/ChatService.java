package com.chatapp.services;

import com.chatapp.dto.ChatMessageRequest;
import com.chatapp.models.Message;

public interface ChatService {
    Message saveMessage(ChatMessageRequest request);
}