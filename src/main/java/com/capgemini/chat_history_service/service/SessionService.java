package com.capgemini.chat_history_service.service;

import com.capgemini.chat_history_service.dto.SessionRequest;
import com.capgemini.chat_history_service.dto.SessionResponse;
import jakarta.servlet.http.HttpSession;

public interface SessionService {
    SessionResponse createSession(SessionRequest sessionRequest, HttpSession httpSession, String sessionId);

    SessionResponse deleteSession(SessionRequest sessionRequest);
}
