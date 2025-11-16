package com.rajnibhatia.smartbabysitting.security;

import com.rajnibhatia.smartbabysitting.model.User;
import com.rajnibhatia.smartbabysitting.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = userRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    // Build a Spring Security UserDetails from our User entity
    String role = u.getRole() != null ? u.getRole().name() : "USER";
    if (!role.startsWith("ROLE_")) role = "ROLE_" + role;

    return org.springframework.security.core.userdetails.User
        .withUsername(u.getEmail())
        .password(u.getPassword())
        .authorities(role)
        .accountExpired(false)
        .accountLocked(false)
        .credentialsExpired(false)
        .disabled(false)
        .build();
    }
}

