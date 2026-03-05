package com.chatapp.services.Impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.chatapp.dto.ChatMessageRequest;
import com.chatapp.models.Message;
import com.chatapp.repository.MessageRepository;
import com.chatapp.services.ChatService;

@Service
public class ChatServiceImpl implements ChatService {

    private final MessageRepository messageRepository;

    public ChatServiceImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public Message saveMessage(ChatMessageRequest request) {
        Message message = new Message();
        message.setSender(request.getSender());
        message.setReceiver(request.getReceiver());
        message.setContent(request.getContent());
        message.setTimestamp(LocalDateTime.now());

        return messageRepository.save(message);
    }
}