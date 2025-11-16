package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Child {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String nature;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private ParentProfile parent;
}

