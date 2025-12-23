package com.nextenti.StudentDetails.controler;

import com.nextenti.StudentDetails.entity.User;
import com.nextenti.StudentDetails.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ===== SIGNUP =====
    @PostMapping("/signup")
    public Map<String, String> signup(@RequestBody User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        if (userRepository.existsByMobile(user.getMobile())) {
            throw new RuntimeException("Mobile number already registered");
        }

        userRepository.save(user);

        return Map.of("message", "Signup successful");
    }

    // ===== LOGIN =====
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> req) {

        String email = req.get("email");
        String password = req.get("password");

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not registered"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return Map.of(
            "token", "dummy-token",
            "email", user.getEmail(),
            "firstName", user.getFirstName()
        );
    }
}
