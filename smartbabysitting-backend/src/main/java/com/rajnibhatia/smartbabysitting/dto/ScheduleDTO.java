package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class ScheduleDTO {
    private Long id;
    private String day;
    private String startTime;
    private String endTime;
    private Long babysitterId;
}
