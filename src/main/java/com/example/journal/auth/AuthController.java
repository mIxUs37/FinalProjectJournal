package com.example.journal.auth;

import com.example.journal.auth.dto.responce.*;
import com.example.journal.auth.dto.request.*;
import com.example.journal.domain.User;
import com.example.journal.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {
        return authService.login(req);
    }

    @GetMapping("/me")
    public MeResponse me(Authentication auth) {
        if (auth == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.UNAUTHORIZED, "Unauthorized"
            );
        }

        User u = userRepository.findByEmail(auth.getName()).orElseThrow();
        var roles = u.getRoles().stream().map(r -> r.getName()).collect(java.util.stream.Collectors.toSet());
        return new MeResponse(u.getId(), u.getEmail(), u.getFullName(), roles);
    }
}
