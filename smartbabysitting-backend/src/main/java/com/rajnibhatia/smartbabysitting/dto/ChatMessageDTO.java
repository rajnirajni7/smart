package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class ChatMessageDTO {
    private Long senderId;
    private Long receiverId;
    private String message;
}

