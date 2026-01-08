package com.capgemini.chat_history_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "citations")
public class Citation {

    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(optional=false)
    @JoinColumn(name="message_id")
    private Message message;

    @Column(name="doc_id")
    private String docId;

    @Column(name="source")
    private String source;

    @Column(name="uri", columnDefinition="TEXT")
    private String uri;

    @Column(name="chunk_id")
    private String chunkId;

    @Column(name="score", precision=10)
    private Double score;

    @Lob
    @Column(name="text_snippet", columnDefinition="TEXT")
    private String textSnippet;

}
