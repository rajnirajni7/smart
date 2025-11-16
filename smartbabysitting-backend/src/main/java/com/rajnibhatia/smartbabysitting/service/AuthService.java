package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.*;
import com.rajnibhatia.smartbabysitting.model.*;
import com.rajnibhatia.smartbabysitting.model.enums.Role;
import com.rajnibhatia.smartbabysitting.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ParentProfileRepository parentRepository;
    private final BabysitterProfileRepository babysitterRepository;
    private final PasswordEncoder passwordEncoder;
    private final com.rajnibhatia.smartbabysitting.security.JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

    userRepository.save(user);

        if (request.getRole() == Role.PARENT) {
            ParentProfile parent = ParentProfile.builder()
                    .user(user)
                    .phone("")
                    .address("")
                    .about("")
                    .build();
            parentRepository.save(parent);
        } else if (request.getRole() == Role.BABYSITTER) {
            BabysitterProfile sitter = BabysitterProfile.builder()
                    .user(user)
                    .bio("")
                    .experience(0)
                    .hourlyRate(0)
                    .location("")
                    .maxChildrenAllowed(0)
                    .approved(false)
                    .build();
            babysitterRepository.save(sitter);
        }

    String token = jwtService.generateToken(user);

    return AuthResponse.builder()
        .token(token)
        .userId(user.getId())
        .fullName(user.getFullName())
        .email(user.getEmail())
        .role(user.getRole().name())
        .build();
    }

    public AuthResponse login(AuthRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email"));

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
    String token = jwtService.generateToken(user);
    return AuthResponse.builder()
        .token(token)
        .userId(user.getId())
        .fullName(user.getFullName())
        .email(user.getEmail())
        .role(user.getRole().name())
        .build();
    }
}

