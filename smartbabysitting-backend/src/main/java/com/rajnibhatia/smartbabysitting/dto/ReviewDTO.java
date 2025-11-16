package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class ReviewDTO {
    private Long id;
    private Long parentId;
    private Long babysitterId;
    private Long bookingId;

    private int rating;
    private String comment;
}
