package com.capgemini.chat_history_service.dto;

import jakarta.validation.constraints.NotBlank;

public class ChatRequest {

    @NotBlank(message = "User Id cannot be empty or blank.")
    public String username;
    public String displayName;
    public String title;

}
