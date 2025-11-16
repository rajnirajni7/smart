package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class BookingDTO {
    private Long id;

    private Long parentId;
    private Long babysitterId;

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    private int numberOfChildren;
    private double totalPrice;
    private String status;
}

