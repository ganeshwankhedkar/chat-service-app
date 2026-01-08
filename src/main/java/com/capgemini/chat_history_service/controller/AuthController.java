package com.capgemini.chat_history_service.controller;

import com.capgemini.chat_history_service.entity.AuthRequest;
import com.capgemini.chat_history_service.util.JwtUtility;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/auth")
@RestController
public class AuthController {

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtUtility jwtUtility;

    @PostMapping(value = "/authenticate")
    public String generateToken(@Valid @RequestBody AuthRequest authRequest){

        try {
            authenticationProvider.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
            return jwtUtility.generateToken(authRequest.getUsername());
        } catch (Exception ex) {
            throw new UsernameNotFoundException("Invalid user request!");
        }
    }
}
