package com.capgemini.chat_history_service.controller;

import com.capgemini.chat_history_service.dto.SessionRequest;
import com.capgemini.chat_history_service.dto.SessionResponse;
import com.capgemini.chat_history_service.serviceimpl.SessionServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/session")
public class SessionController {

    private final SessionServiceImpl sessionServiceImpl;

    public SessionController(SessionServiceImpl sessionServiceImpl) {
        this.sessionServiceImpl = sessionServiceImpl;
    }

    @Operation(summary = "delete session")
    @PostMapping("/delete")
    public ResponseEntity<SessionResponse> deleteSession(@Valid @RequestBody SessionRequest sessionRequest){
        return ResponseEntity.ok(sessionServiceImpl.deleteSession(sessionRequest));
    }

    @Operation(summary = "create new session")
    @PostMapping("/create")
    public ResponseEntity<?> createSession(@Valid @RequestBody SessionRequest sessionRequest, HttpSession httpSession){
        return ResponseEntity.ok(sessionServiceImpl.createSession(sessionRequest, httpSession, null));
    }

    @Operation(summary = "rename existing session")
    @PostMapping("/rename")
    public ResponseEntity<?> renameSession(@Valid @RequestBody SessionRequest sessionRequest, HttpSession httpSession){
        return ResponseEntity.ok(sessionServiceImpl.createSession(sessionRequest, httpSession, sessionRequest.sessionId));
    }
}
