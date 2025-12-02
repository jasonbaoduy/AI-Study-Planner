package com.example.smartstudy.controller;

import com.example.smartstudy.model.User;
import com.example.smartstudy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        System.out.println("🟢 Register request for email: " + user.getEmail());

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            System.out.println("⚠️ Email already registered: " + user.getEmail());
            return ResponseEntity.badRequest().body("Email already registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        System.out.println("✅ User registered successfully: " + user.getEmail());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        System.out.println("🟡 Login attempt for email: " + loginRequest.getEmail());

        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());
        if (userOpt.isEmpty()) {
            System.out.println("❌ Email not found: " + loginRequest.getEmail());
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        User user = userOpt.get();
        System.out.println("🔹 Found user: " + user.getEmail());
        System.out.println("🔹 Checking password...");

        boolean matches = passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());
        System.out.println("🔹 Password match result: " + matches);

        if (!matches) {
            System.out.println("❌ Invalid password for: " + user.getEmail());
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        System.out.println("✅ Login successful for: " + user.getEmail());
        return ResponseEntity.ok(user);
    }
}
