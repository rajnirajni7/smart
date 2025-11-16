package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.ChatMessageDTO;
import com.rajnibhatia.smartbabysitting.model.ChatMessage;
import com.rajnibhatia.smartbabysitting.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatMessageRepository repo;

    public ChatMessage save(ChatMessageDTO dto) {
        ChatMessage msg = ChatMessage.builder()
                .senderId(dto.getSenderId())
                .receiverId(dto.getReceiverId())
                .message(dto.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return repo.save(msg);
    }

    public List<ChatMessage> getChatHistory(Long user1, Long user2) {
        List<ChatMessage> list = new ArrayList<>();
        list.addAll(repo.findBySenderIdAndReceiverIdOrderByTimestampAsc(user1, user2));
        list.addAll(repo.findBySenderIdAndReceiverIdOrderByTimestampAsc(user2, user1));
        return list.stream().sorted((a, b) -> a.getTimestamp().compareTo(b.getTimestamp())).toList();
    }
}

