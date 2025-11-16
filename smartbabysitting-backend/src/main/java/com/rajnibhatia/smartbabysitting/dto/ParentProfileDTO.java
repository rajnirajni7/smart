package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class ParentProfileDTO {
    private Long id;
    private Long userId;
    private String phone;
    private String address;
    private String about;
}

