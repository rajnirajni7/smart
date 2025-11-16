package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CreateBookingRequest {
    private Long parentId;
    private Long babysitterId;

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    private int numberOfChildren;
}
