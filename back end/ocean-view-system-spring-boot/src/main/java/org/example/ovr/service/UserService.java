package org.example.ovr.service;



import org.example.ovr.Entity.User;
import org.example.ovr.dto.UserDTO;
import org.example.ovr.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User addUser(UserDTO dto) {
        System.out.println("[DEBUG] Creating user: " + dto.getName() + " | " + dto.getEmail());

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail().trim().toLowerCase());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole() != null ? dto.getRole() : "USER"); // default role

        User savedUser = userRepository.save(user);
        System.out.println("[DEBUG] User saved with role: " + savedUser.getRole());
        return savedUser;
    }

    // ===== FIND BY EMAIL =====
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email.trim().toLowerCase());
    }

    // ===== LOGIN CHECK =====
    public boolean canLogin(User user, String rawPassword) {
        boolean passwordMatches = passwordEncoder.matches(rawPassword.trim(), user.getPassword());
        System.out.println("[DEBUG] Login attempt: " + user.getEmail() + " | passwordMatches=" + passwordMatches);
        return passwordMatches;
    }

    // ===== GET ALL USERS =====
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}