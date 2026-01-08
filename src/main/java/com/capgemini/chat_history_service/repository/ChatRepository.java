package com.capgemini.chat_history_service.repository;

import com.capgemini.chat_history_service.entity.Chat;
import com.capgemini.chat_history_service.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ChatRepository extends JpaRepository<Chat, UUID> {
    List<Chat> findByUser(UserAccount userAccount);
}
