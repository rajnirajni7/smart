package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;
import com.rajnibhatia.smartbabysitting.model.enums.Role;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
    
    // admin can suspend accounts
    private boolean suspended = false;
}



