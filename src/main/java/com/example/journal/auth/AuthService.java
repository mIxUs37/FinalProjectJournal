package com.example.journal.auth;

import com.example.journal.auth.dto.responce.*;
import com.example.journal.auth.dto.request.*;
import com.example.journal.auth.jwt.JwtService;
import com.example.journal.domain.User;
import com.example.journal.repository.RoleRepository;
import com.example.journal.repository.UserRepository;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email)) {
            throw new IllegalArgumentException("Email already used");
        }

        var studentRole = roleRepository.findByName("STUDENT")
                .orElseThrow(() -> new IllegalStateException("Role STUDENT not found"));

        User u = new User();
        u.setEmail(req.email);
        u.setFullName(req.fullName);
        u.setPasswordHash(passwordEncoder.encode(req.password));
        u.getRoles().add(studentRole);

        u = userRepository.save(u);

        String token = jwtService.generateToken(u.getEmail(), Map.of(
                "roles", u.getRoles().stream().map(r -> r.getName()).collect(Collectors.toList())
        ));
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email, req.password)
        );

        User u = userRepository.findByEmail(req.email)
                .orElseThrow(() -> new IllegalStateException("User not found"));

        String token = jwtService.generateToken(u.getEmail(), Map.of(
                "roles", u.getRoles().stream().map(r -> r.getName()).collect(Collectors.toList())
        ));
        return new AuthResponse(token);
    }
}
