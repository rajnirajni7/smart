package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class CreateReviewRequest {
    private Long bookingId;
    private Long parentId;
    private Long babysitterId;

    private int rating;
    private String comment;
}

