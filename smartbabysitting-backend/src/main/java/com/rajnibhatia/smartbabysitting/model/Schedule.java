package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String day;

    private String startTime;

    private String endTime;

    @ManyToOne
    @JoinColumn(name = "babysitter_id")
    private BabysitterProfile babysitter;
}

