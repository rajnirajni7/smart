package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class ChildDTO {
    private Long id;
    private String name;
    private int age;
    private String nature;
    private Long parentId;
}

