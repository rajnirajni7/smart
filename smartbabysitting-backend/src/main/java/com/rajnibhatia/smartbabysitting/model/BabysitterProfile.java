package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BabysitterProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;

    private int experience;

    private double hourlyRate;

    private String location;

    private int maxChildrenAllowed;

    private boolean approved = false;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "babysitter", cascade = CascadeType.ALL)
    private List<Schedule> schedule;

    @OneToMany(mappedBy = "babysitter", cascade = CascadeType.ALL)
    private List<Review> reviews;
}

