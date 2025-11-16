package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.ChatMessageDTO;
import com.rajnibhatia.smartbabysitting.model.ChatMessage;
import com.rajnibhatia.smartbabysitting.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    // -------------------------------------------------------
    // Realtime messaging endpoint
    // -------------------------------------------------------
    @MessageMapping("/send")
    public void sendMessage(ChatMessageDTO dto) {

        ChatMessage saved = chatService.save(dto);

        // Send message to receiver
        messagingTemplate.convertAndSend(
                "/queue/messages/" + dto.getReceiverId(),
                saved
        );
    }

    // -------------------------------------------------------
    // Fetch chat history between two users
    // -------------------------------------------------------
    @GetMapping("/history/{user1}/{user2}")
    public List<ChatMessage> getHistory(
            @PathVariable Long user1,
            @PathVariable Long user2
    ) {
        return chatService.getChatHistory(user1, user2);
    }
}

