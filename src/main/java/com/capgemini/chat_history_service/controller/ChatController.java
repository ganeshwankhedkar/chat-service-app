package com.capgemini.chat_history_service.controller;

import com.capgemini.chat_history_service.dto.ChatRequest;
import com.capgemini.chat_history_service.dto.ChatResponse;
import com.capgemini.chat_history_service.dto.MessageRequest;
import com.capgemini.chat_history_service.dto.MessageResponse;
import com.capgemini.chat_history_service.serviceimpl.ChatServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatServiceImpl chatServiceImpl;

    public ChatController(ChatServiceImpl chatServiceImpl) {
        this.chatServiceImpl = chatServiceImpl;
    }

    @Operation(summary = "create new chats")
    @PostMapping("/chats")
    public ResponseEntity<ChatResponse> createChat(@Valid @RequestBody ChatRequest req, HttpSession httpSession) {
        String sessionId = httpSession.getId();
        return ResponseEntity.ok(chatServiceImpl.createChat(req));
    }

    @Operation(summary = "add new messages to chat")
    @PostMapping("/messages")
    public ResponseEntity<MessageResponse> appendMessage(@Valid @RequestBody MessageRequest req) {
        return ResponseEntity.ok(chatServiceImpl.appendMessage(req));
    }

    @Operation(summary = "retrieve chats for specific user")
    @GetMapping("/users/{username}/chats")
    public ResponseEntity<List<ChatResponse>> listUserChats(@PathVariable String username) {
        return ResponseEntity.ok(chatServiceImpl.listUserChats(username));
    }

    @Operation(summary = "retrieve messages from specific chat")
    @GetMapping("/chats/{chatId}/messages")
    public ResponseEntity<List<MessageResponse>> listMessages(@PathVariable UUID chatId) {
        return ResponseEntity.ok(chatServiceImpl.listMessages(chatId));
    }
}

