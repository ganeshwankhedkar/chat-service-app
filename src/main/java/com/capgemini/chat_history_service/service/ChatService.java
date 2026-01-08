package com.capgemini.chat_history_service.service;

import com.capgemini.chat_history_service.dto.ChatRequest;
import com.capgemini.chat_history_service.dto.ChatResponse;
import com.capgemini.chat_history_service.dto.MessageRequest;
import com.capgemini.chat_history_service.dto.MessageResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface ChatService {
    @Transactional
    ChatResponse createChat(ChatRequest req);

    @Transactional
    MessageResponse appendMessage(MessageRequest req);

    @Transactional(readOnly = true)
    List<ChatResponse> listUserChats(String username);

    @Transactional(readOnly = true)
    List<MessageResponse> listMessages(UUID chatId);
}
