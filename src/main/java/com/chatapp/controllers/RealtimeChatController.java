package com.chatapp.controllers;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.chatapp.dto.ChatMessageRequest;
import com.chatapp.dto.ChatMessageResponse;
import com.chatapp.models.Message;
import com.chatapp.services.ChatService;

@Controller
public class RealtimeChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    public RealtimeChatController(ChatService chatService,
                                  SimpMessagingTemplate messagingTemplate) {
        this.chatService = chatService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.private")
    public void sendPrivateMessage(ChatMessageRequest request) {

        Message savedMessage = chatService.saveMessage(request);

        ChatMessageResponse response = new ChatMessageResponse();
        response.setSender(savedMessage.getSender());
        response.setContent(savedMessage.getContent());
        response.setTimestamp(savedMessage.getTimestamp());

        messagingTemplate.convertAndSendToUser(
                request.getReceiver(),
                "/queue/messages",
                response
        );
    }
}