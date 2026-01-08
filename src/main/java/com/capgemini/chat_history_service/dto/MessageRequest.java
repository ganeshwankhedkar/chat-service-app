package com.capgemini.chat_history_service.dto;

import com.capgemini.chat_history_service.entity.Roles;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public class MessageRequest {


    @NotNull
    public UUID chatId;

    @NotNull
    public Roles role;

    @NotBlank
    public String content;

    public String modelName;
    public Integer inputTokens;
    public Integer outputTokens;
    public Integer latencyMs;
    public String error;

    public List<CitationRequest> citations;

}
