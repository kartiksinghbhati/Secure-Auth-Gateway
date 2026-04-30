package com.kartik.bhati.secure.auth.controller;

import com.kartik.bhati.secure.auth.entity.CurrentUser;
import com.kartik.bhati.secure.auth.entity.User;
import com.kartik.bhati.secure.auth.enums.MfaCodeType;
import com.kartik.bhati.secure.auth.enums.MfaDeliveryMethod;
import com.kartik.bhati.secure.auth.model.AuthResponse;
import com.kartik.bhati.secure.auth.model.ChangePasswordRequest;
import com.kartik.bhati.secure.auth.model.LoginRequest;
import com.kartik.bhati.secure.auth.model.RegisterRequest;
import com.kartik.bhati.secure.auth.service.AuthService;
import com.kartik.bhati.secure.auth.service.MfaService;
import com.kartik.bhati.secure.auth.util.AuthData;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final MfaService mfaService;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest user) {
        User registeredUser = authService.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "User registered successfully. Please check your email for verification code.",
                "userId", registeredUser.getId()
        ));
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            String message = e.getMessage();

            // Handle EMAIL_NOT_VERIFIED exception
            if (message.startsWith("EMAIL_NOT_VERIFIED:")) {
                Long userId = Long.parseLong(message.split(":")[1]);
                return ResponseEntity.status(403).body(Map.of(
                        "error", "EMAIL_NOT_VERIFIED",
                        "message", "Please verify your email before logging in",
                        "userId", userId
                ));
            }

            // Handle MFA_REQUIRED exception
            if (message.startsWith("MFA_REQUIRED:")) {
                String[] parts = message.split(":");
                Long userId = Long.parseLong(parts[1]);
                String[] methods = parts.length > 2 ? parts[2].split(",") : new String[]{"EMAIL"};
                String maskedEmail = parts.length > 3 ? parts[3] : "";
                String maskedPhone = parts.length > 4 ? parts[4] : "";

                return ResponseEntity.status(202).body(Map.of(
                        "mfaRequired", true,
                        "message", "Please select a verification method",
                        "userId", userId,
                        "availableMethods", methods,
                        "maskedEmail", maskedEmail,
                        "maskedPhone", maskedPhone
                ));
            }

            // Handle other exceptions
            return ResponseEntity.status(401).body(Map.of("error", message));
        }
    }


    @PostMapping("/send-mfa-code")
    public ResponseEntity<?> sendMfaCode(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.parseLong(request.get("userId").toString());
            String methodStr = (String) request.get("method");
            MfaDeliveryMethod method = MfaDeliveryMethod.valueOf(methodStr);

            mfaService.generateAndSendCode(userId, MfaCodeType.LOGIN, method);

            return ResponseEntity.ok(Map.of(
                    "message", "Verification code sent via " + method
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // logout handled by Spring Security /logout endpoint

    /**
     * Refresh access token using refresh token
     * @param refreshToken Refresh token string
     * @return Response entity with new tokens
     */
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestParam("token") String refreshToken) {
        try {
            AuthResponse response = authService.refresh(refreshToken);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }


    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        CurrentUser user = AuthData.getCurrentUser(authentication);
        if (user == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        return ResponseEntity.ok(user);
    }


    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePasswordRequest req) {
        authService.changePassword(req);
        return ResponseEntity.ok("Password updated");
    }


    @GetMapping("/auth-type")
    public ResponseEntity<Map<String, String>> authType() {
        return ResponseEntity.ok(Map.of("Auth Type", authService.getAuthType().name()));
    }


    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> request) {
        try {
            String email = request.get("email");
            authService.forgotPassword(email);
            return ResponseEntity.ok(Map.of("message", "Password reset code sent to your email"));
        } catch (Exception e) {
            log.error("Forgot password failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        try {
            String email = request.get("email");
            String code = request.get("code");
            String newPassword = request.get("newPassword");

            authService.resetPassword(email, code, newPassword);
            return ResponseEntity.ok(Map.of("message", "Password reset successfully. You can now login with your new password."));
        } catch (Exception e) {
            log.error("Reset password failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

}
