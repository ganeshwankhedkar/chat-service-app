package com.capgemini.chat_history_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sessions")
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "session_id")
    private String sessionId;

    @Column(name = "session_name")
    private String sessionName;

    @Column(name = "sender")
    private String sender;

    @ManyToOne(optional = true)
    @JoinColumn(name = "chat_id")
    private Chat chat;

    @Column(name="created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "favorite", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean isFavorite;
}
