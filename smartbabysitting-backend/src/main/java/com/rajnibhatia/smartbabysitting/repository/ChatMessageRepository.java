package com.rajnibhatia.smartbabysitting.repository;

import com.rajnibhatia.smartbabysitting.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findBySenderIdAndReceiverIdOrderByTimestampAsc(Long senderId, Long receiverId);

    List<ChatMessage> findByReceiverIdAndSenderIdOrderByTimestampAsc(Long receiverId, Long senderId);
}
