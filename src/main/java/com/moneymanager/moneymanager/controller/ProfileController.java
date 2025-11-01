package com.moneymanager.moneymanager.controller;


import com.moneymanager.moneymanager.dto.ProfileDTO;
import com.moneymanager.moneymanager.service.EmaiService;
import com.moneymanager.moneymanager.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1.0")
public class ProfileController {

    private final ProfileService profileService;
    private final EmaiService emaiService;

    @PostMapping("/register")
    public ResponseEntity<ProfileDTO> registerProfile(@RequestBody ProfileDTO profileDTO) {
        ProfileDTO registerProfile = profileService.registerProfile(profileDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerProfile);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginRequest) {
        Map<String, Object> response = new HashMap<>();
        String email = loginRequest.get("email");
        // String password = loginRequest.get("password"); // TODO: Use password for authentication

        // TODO: Implement proper authentication logic with JWT
        // 1. Verify user credentials with profileService
        // 2. Generate JWT token
        // 3. Return token in response
        response.put("status", "success");
        response.put("message", "Login endpoint is working. Implement authentication logic.");
        response.put("email", email);
        
        return ResponseEntity.ok(response);
    }

    // Test endpoint to verify email configuration
    @GetMapping("/test-email")
    public ResponseEntity<Map<String, String>> testEmail(@RequestParam String email) {
        Map<String, String> response = new HashMap<>();
        try {
            emaiService.sendEmail(email, "Test Email from Money Manager",
                "This is a test email to verify your email configuration is working correctly.");
            response.put("status", "success");
            response.put("message", "Test email sent successfully to " + email);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to send email: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/activate")
    public ResponseEntity<String> activateProfile(@RequestParam String token){
        boolean isActivate = profileService.activationToken(token);

        if(isActivate){
            return ResponseEntity.ok("Your profile is activated");
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Something went wrong may be your profile is already created or else try another email");
        }
    }
}
