package com.example.auth_backend.controller;

import com.example.auth_backend.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    // ================= SIGNUP =================
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String password = req.get("password");

        String result = auth.signup(email, password);

        if ("USER_ALREADY_EXISTS".equals(result)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }

        return ResponseEntity.ok("Account created successfully");
    }


    // ================= LOGIN (UPDATED) =================
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> req) {

        String email = req.get("email");
        String password = req.get("password");

        String result = auth.login(email, password);

        if ("USER_NOT_FOUND".equals(result)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Invalid username");
        }

        if ("INVALID_PASSWORD".equals(result)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Incorrect password");
        }

        // SUCCESS → return JWT/token
        return ResponseEntity.ok(result);
    }

    // ================= SEND OTP =================
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestBody Map<String, String> req) {

        String email = req.get("email");

        if (email == null || email.isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Email is required");
        }

        String otp = auth.sendOtp(email);

        if (otp == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Email not found");
        }

        return ResponseEntity.ok(otp);
    }

    // ================= VERIFY OTP =================
    @PostMapping("/verify-otp")
    public ResponseEntity<Boolean> verifyOtp(@RequestBody Map<String, String> req) {
        return ResponseEntity.ok(
                auth.verifyOtp(req.get("email"), req.get("otp"))
        );
    }

    // ================= RESET PASSWORD =================
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> req) {
        return ResponseEntity.ok(
                auth.resetPassword(req.get("email"), req.get("newPassword"))
        );
    }

}
