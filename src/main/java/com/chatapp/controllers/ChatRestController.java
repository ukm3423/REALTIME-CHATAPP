package com.chatapp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chatapp.models.Message;
import com.chatapp.repository.MessageRepository;

@RestController
@RequestMapping("/api/chat")
public class ChatRestController {

    private final MessageRepository repository;

    public ChatRestController(MessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/history")
    public List<Message> getChatHistory(
            @RequestParam String sender,
            @RequestParam String receiver) {

        return repository.findBySenderAndReceiver(sender, receiver);
    }
}