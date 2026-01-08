package com.capgemini.chat_history_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional=false)
    @JoinColumn(name="chat_id")
    private Chat chat;

    @Enumerated(EnumType.STRING)
    private Roles role;

    @Lob
    @Column(columnDefinition="TEXT", nullable=false)
    private String content;

    @Column(name="created_at")
    private Instant createdAt = Instant.now();

    @Column(name="model_name")
    private String modelName;

    @Column(name="input_tokens")
    private Integer inputTokens;

    @Column(name="output_tokens")
    private Integer outputTokens;

    @Column(name="latency_ms")
    private Integer latencyMs;

    @Column(name="error")
    private String error;

}
