package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class BabysitterProfileDTO {
    private Long id;
    private Long userId;
    private String bio;
    private int experience;
    private double hourlyRate;
    private String location;
    private int maxChildrenAllowed;
    private boolean approved;
}

