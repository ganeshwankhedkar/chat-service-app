package com.capgemini.chat_history_service.dto;

import com.capgemini.chat_history_service.entity.Roles;

import java.util.List;
import java.util.UUID;

public class MessageResponse {

    public UUID id;
    public UUID chatId;
    public Roles role;
    public String content;
    public String createdAt;
    public String modelName;
    public Integer inputTokens;
    public Integer outputTokens;
    public Integer latencyMs;
    public String error;
    public List<CitationResponse> citations;

}
