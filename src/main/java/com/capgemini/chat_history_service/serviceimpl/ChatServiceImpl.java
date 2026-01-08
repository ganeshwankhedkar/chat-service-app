package com.capgemini.chat_history_service.serviceimpl;

import com.capgemini.chat_history_service.dto.*;
import com.capgemini.chat_history_service.entity.Chat;
import com.capgemini.chat_history_service.entity.Citation;
import com.capgemini.chat_history_service.entity.Message;
import com.capgemini.chat_history_service.entity.UserAccount;
import com.capgemini.chat_history_service.repository.ChatRepository;
import com.capgemini.chat_history_service.repository.CitationRepository;
import com.capgemini.chat_history_service.repository.MessageRepository;
import com.capgemini.chat_history_service.repository.UserRepository;
import com.capgemini.chat_history_service.service.ChatService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final ChatRepository chatRepository;
    private final MessageRepository messageRepository;
    private final CitationRepository citationRepository;

    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    public ChatServiceImpl(UserRepository userRepository,
                           ChatRepository chatRepository,
                           MessageRepository messageRepository,
                           CitationRepository citationRepository) {
        this.userRepository = userRepository;
        this.chatRepository = chatRepository;
        this.messageRepository = messageRepository;
        this.citationRepository = citationRepository;
    }

    @Override
    @Transactional
    public ChatResponse createChat(ChatRequest req) {
        UserAccount user = (UserAccount) userRepository.findByUsername(req.username)
                .orElseGet(() -> {
                    UserAccount u = new UserAccount();
                    u.setUsername(req.username);
                    u.setDisplayName(req.displayName);
                    return userRepository.save(u);
                });

        Chat chat = new Chat();
        chat.setUser(user);
        chat.setTitle(req.title != null ? req.title : "Untitled Chat");
        chat = chatRepository.save(chat);

        ChatResponse resp = new ChatResponse();
        resp.id = chat.getId();
        resp.title = chat.getTitle();
        resp.username = user.getUsername();
        resp.displayName = user.getDisplayName();
        resp.createdAt = ISO.format(chat.getCreatedAt().atOffset(ZoneOffset.UTC));
        return resp;
    }

    @Override
    @Transactional
    public MessageResponse appendMessage(MessageRequest req) {
        Chat chat = chatRepository.findById(req.chatId)
                .orElseThrow(() -> new NoSuchElementException("Chat not found: " + req.chatId));

        Message m = new Message();
        m.setChat(chat);
        m.setRole(req.role);
        m.setContent(req.content);
        m.setModelName(req.modelName);
        m.setInputTokens(req.inputTokens);
        m.setOutputTokens(req.outputTokens);
        m.setLatencyMs(req.latencyMs);
        m.setError(req.error);
        m = messageRepository.save(m);

        List<CitationResponse> citationResponses = new ArrayList<>();
        if (req.citations != null) {
            for (CitationRequest c : req.citations) {
                Citation entity = new Citation();
                entity.setMessage(m);
                entity.setDocId(c.docId);
                entity.setSource(c.source);
                entity.setUri(c.uri);
                entity.setChunkId(c.chunkId);
                entity.setScore(c.score);
                entity.setTextSnippet(c.textSnippet);
                entity = citationRepository.save(entity);

                CitationResponse cr = new CitationResponse();
                cr.id = entity.getId().toString();
                cr.docId = entity.getDocId();
                cr.source = entity.getSource();
                cr.uri = entity.getUri();
                cr.chunkId = entity.getChunkId();
                cr.score = entity.getScore();
                cr.textSnippet = entity.getTextSnippet();
                citationResponses.add(cr);
            }
        }

        MessageResponse resp = new MessageResponse();
        resp.id = m.getId();
        resp.chatId = chat.getId();
        resp.role = m.getRole();
        resp.content = m.getContent();
        resp.createdAt = ISO.format(m.getCreatedAt().atOffset(ZoneOffset.UTC));
        resp.modelName = m.getModelName();
        resp.inputTokens = m.getInputTokens();
        resp.outputTokens = m.getOutputTokens();
        resp.latencyMs = m.getLatencyMs();
        resp.error = m.getError();
        resp.citations = citationResponses;
        return resp;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatResponse> listUserChats(String username) {
        UserAccount user = (UserAccount) userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + username));
        return chatRepository.findByUser(user).stream().map(chat -> {
            ChatResponse resp = new ChatResponse();
            resp.id = chat.getId();
            resp.title = chat.getTitle();
            resp.username = username;
            resp.displayName = user.getDisplayName();
            resp.createdAt = ISO.format(chat.getCreatedAt().atOffset(ZoneOffset.UTC));
            return resp;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageResponse> listMessages(UUID chatId) {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new NoSuchElementException("Chat not found: " + chatId));
        List<Message> msgs = messageRepository.findByChatOrderByCreatedAtAsc(chat);
        return msgs.stream().map(m -> {
            MessageResponse resp = new MessageResponse();
            resp.id = m.getId();
            resp.chatId = chat.getId();
            resp.role = m.getRole();
            resp.content = m.getContent();
            resp.createdAt = ISO.format(m.getCreatedAt().atOffset(ZoneOffset.UTC));
            resp.modelName = m.getModelName();
            resp.inputTokens = m.getInputTokens();
            resp.outputTokens = m.getOutputTokens();
            resp.latencyMs = m.getLatencyMs();
            resp.error = m.getError();
            resp.citations = citationRepository.findByMessage(m).stream().map(c -> {
                CitationResponse cr = new CitationResponse();
                cr.id = c.getId().toString();
                cr.docId = c.getDocId();
                cr.source = c.getSource();
                cr.uri = c.getUri();
                cr.chunkId = c.getChunkId();
                cr.score = c.getScore();
                cr.textSnippet = c.getTextSnippet();
                return cr;
            }).collect(Collectors.toList());
            return resp;
        }).collect(Collectors.toList());
    }
}

