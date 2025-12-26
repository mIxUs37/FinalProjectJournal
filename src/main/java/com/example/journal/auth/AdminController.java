package com.example.journal.auth;

import com.example.journal.repository.RoleRepository;
import com.example.journal.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public AdminController(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/users/{userId}/make-teacher")
    public String makeTeacher(@PathVariable Long userId) {
        var user = userRepository.findById(userId).orElseThrow();
        var teacher = roleRepository.findByName("TEACHER").orElseThrow();

        user.getRoles().add(teacher);
        userRepository.save(user);

        return "ok";
    }
}
