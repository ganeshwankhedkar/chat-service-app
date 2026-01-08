package com.capgemini.chat_history_service.dto;

import com.capgemini.chat_history_service.entity.Chat;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;
import java.util.UUID;

public class SessionRequest {
    public String sessionId;

    @NotBlank(message = "Session name cannot be blank or empty.")
    public String sessionName;
    public String sender;
    public boolean isFavorite;
}
