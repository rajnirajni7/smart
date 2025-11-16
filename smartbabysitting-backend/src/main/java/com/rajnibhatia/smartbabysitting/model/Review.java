package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int rating;

    private String comment;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private ParentProfile parent;

    @ManyToOne
    @JoinColumn(name = "babysitter_id")
    private BabysitterProfile babysitter;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}

