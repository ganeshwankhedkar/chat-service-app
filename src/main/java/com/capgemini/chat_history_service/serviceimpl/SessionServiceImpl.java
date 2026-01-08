package com.capgemini.chat_history_service.serviceimpl;

import com.capgemini.chat_history_service.dto.SessionRequest;
import com.capgemini.chat_history_service.dto.SessionResponse;
import com.capgemini.chat_history_service.entity.Session;
import com.capgemini.chat_history_service.repository.SessionRepository;
import com.capgemini.chat_history_service.service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

@Service
public class SessionServiceImpl implements SessionService {

    private final SessionRepository sessionRepository;

    public SessionServiceImpl(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Override
    public SessionResponse createSession(SessionRequest sessionRequest, HttpSession httpSession, String sessionId){
        String id = String.valueOf(httpSession.getId());


        if(Objects.isNull(sessionId)){
            Session session = new Session();
            session.setSessionId(httpSession.getId());
            session.setSessionName(sessionRequest.sessionName);
            session.setSender(sessionRequest.sender);
            session.setFavorite(sessionRequest.isFavorite);

            sessionRepository.save(session);

            SessionResponse sessionResponse = new SessionResponse();
            sessionResponse.sessionId = httpSession.getId();
            sessionResponse.sessionName = sessionRequest.sessionName;
            sessionResponse.isFavorite = sessionRequest.isFavorite;
            sessionResponse.response = "Session created successfully.";

            return sessionResponse;
        } else {
            Optional<Session> sessionData = sessionRepository.findBySessionId(sessionId);

            if(!sessionData.isEmpty()){
                Session session = new Session();
                session.setId(sessionData.get().getId());
                session.setSessionId(sessionId);
                session.setSessionName(sessionRequest.sessionName);
                session.setSender(sessionData.get().getSender());
                session.setFavorite(sessionRequest.isFavorite);

                sessionRepository.save(session);

                SessionResponse sessionResponse = new SessionResponse();
                sessionResponse.sessionId = httpSession.getId();
                sessionResponse.sessionName = sessionRequest.sessionName;
                sessionResponse.isFavorite = sessionRequest.isFavorite;
                sessionResponse.response = "Session updated successfully.";

                return sessionResponse;
            }
        }

        SessionResponse sessionResponse = new SessionResponse();
        sessionResponse.response = "Session with id "+sessionId+" does not exists.";

        return sessionResponse;

    }

    @Override
    public SessionResponse deleteSession(SessionRequest sessionRequest){

        if(Objects.nonNull(sessionRequest.sessionId) && !sessionRequest.sessionId.isEmpty()){
            Session session = sessionRepository.findBySessionId(sessionRequest.sessionId).orElseThrow(() -> new NoSuchElementException("Session does not exists."));
            if(session != null){
                sessionRepository.delete(session);
            }
        }

        SessionResponse sessionResponse = new SessionResponse();
        sessionResponse.response = "Session deleted successfully.";

        return sessionResponse;
    }
}
