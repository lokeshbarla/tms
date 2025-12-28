package com.example.auth_backend.service;

import com.example.auth_backend.entity.LoginHistory;
import com.example.auth_backend.entity.Otp;
import com.example.auth_backend.entity.User;
import com.example.auth_backend.repository.LoginHistoryRepository;
import com.example.auth_backend.repository.OtpRepository;
import com.example.auth_backend.repository.UserRepository;
import com.example.auth_backend.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final OtpRepository otpRepo;
    private final LoginHistoryRepository historyRepo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder;

    public AuthService(UserRepository userRepo,
                       OtpRepository otpRepo,
                       LoginHistoryRepository historyRepo,
                       JwtUtil jwtUtil,
                       BCryptPasswordEncoder encoder) {

        this.userRepo = userRepo;
        this.otpRepo = otpRepo;
        this.historyRepo = historyRepo;
        this.jwtUtil = jwtUtil;
        this.encoder = encoder;
    }

    /* ================= SIGNUP ================= */
    public String signup(String email, String password) {
        if (userRepo.findByUsername(email) != null) {
            return "USER_ALREADY_EXISTS";
        }

        userRepo.save(new User(email, encoder.encode(password)));
        return "ACCOUNT_CREATED";
    }


    /* ================= LOGIN ================= */
    public String login(String email, String password) {

        User user = userRepo.findByUsername(email);

        if (user == null) {
            return "USER_NOT_FOUND";
        }

        if (!encoder.matches(password, user.getPassword())) {
            return "INVALID_PASSWORD";
        }

        historyRepo.save(new LoginHistory(email));
        return jwtUtil.generateToken(email);
    }

    /* ================= CHECK EMAIL EXISTS ================= */
    public boolean emailExists(String email) {
        return userRepo.findByUsername(email) != null;
    }

    /* ================= SEND OTP ================= */
    public String sendOtp(String email) {

        if (!emailExists(email)) {
            return null;
        }

        String otp = String.format("%06d", new Random().nextInt(999999));

        Otp existingOtp = otpRepo.findByEmail(email);

        if (existingOtp == null) {
            otpRepo.save(new Otp(email, otp));
        } else {
            existingOtp.setOtp(otp);
            otpRepo.save(existingOtp);
        }

        return otp; // ⚠ only for testing
    }

    /* ================= VERIFY OTP ================= */
    public boolean verifyOtp(String email, String otp) {

        Otp storedOtp = otpRepo.findByEmail(email);

        return storedOtp != null && storedOtp.getOtp().equals(otp);
    }

    /* ================= RESET PASSWORD (UPDATED) ================= */
    public String resetPassword(String email, String newPassword) {

        User user = userRepo.findByUsername(email);
        if (user == null) {
            return "USER_NOT_FOUND";
        }

        // Optional: ensure OTP was verified earlier
        Otp otp = otpRepo.findByEmail(email);
        if (otp == null) {
            return "OTP_NOT_VERIFIED";
        }

        user.setPassword(encoder.encode(newPassword));
        userRepo.save(user);

        // Remove OTP after successful reset
        otpRepo.delete(otp);

        return "PASSWORD_UPDATED";
    }
}
