package org.example.ovr.Controller;


import org.example.ovr.Entity.User;
import org.example.ovr.Exception.ApiResponse;
import org.example.ovr.dto.LoginDTO;
import org.example.ovr.dto.UserDTO;
import org.example.ovr.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<String>> signup(@RequestBody UserDTO userDTO) {
        if (userService.findByEmail(userDTO.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(400, "Email already registered", null));
        }

        userService.addUser(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "User registered successfully", "Success"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, String>>> login(@RequestBody LoginDTO loginDTO) {
        Optional<User> optionalUser = userService.findByEmail(loginDTO.getEmail());

        if (optionalUser.isEmpty() || !userService.canLogin(optionalUser.get(), loginDTO.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(401, "Invalid credentials", null));
        }

        User user = optionalUser.get();

        Map<String, String> data = new HashMap<>();
        data.put("email", user.getEmail());
        data.put("name", user.getName());
        data.put("role", user.getRole()); // ✅ include role here

        return ResponseEntity.ok(new ApiResponse<>(200, "Login successful", data));
    }
}