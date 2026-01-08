package com.capgemini.chat_history_service.repository;

import com.capgemini.chat_history_service.entity.Chat;
import com.capgemini.chat_history_service.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    List<Message> findByChatOrderByCreatedAtAsc(Chat chat);
}
