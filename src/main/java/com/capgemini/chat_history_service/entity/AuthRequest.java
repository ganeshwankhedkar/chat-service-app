package com.capgemini.chat_history_service.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {

    @NotBlank(message = "Username cannot be empty or blank.")
    private String username;

    @NotBlank(message = "Please enter password.")
    private String password;
}
