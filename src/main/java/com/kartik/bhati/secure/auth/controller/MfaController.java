package com.kartik.bhati.secure.auth.controller;

import com.kartik.bhati.secure.auth.enums.MfaCodeType;
import com.kartik.bhati.secure.auth.model.AuthResponse;
import com.kartik.bhati.secure.auth.service.MfaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class MfaController {

    private final MfaService mfaService;

    @PostMapping("/verify-email")
    public ResponseEntity<?> verifyEmail(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            String code = request.get("code").toString();

            mfaService.verifyEmailAndActivate(userId, code);
            return ResponseEntity.ok(Map.of("message", "Email verified successfully. You can now log in."));
        } catch (Exception e) {
            log.error("Email verification failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @PostMapping("/verify-mfa")
    public ResponseEntity<?> verifyMfa(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            String code = request.get("code").toString();

            AuthResponse authResponse = mfaService.verifyMfaAndGenerateTokens(userId, code);
            return ResponseEntity.ok(authResponse);
        } catch (Exception e) {
            log.error("MFA verification failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @PostMapping("/resend-code")
    public ResponseEntity<?> resendCode(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            String typeStr = request.get("type").toString();
            MfaCodeType type = MfaCodeType.valueOf(typeStr);

            mfaService.resendCode(userId, type);
            return ResponseEntity.ok(Map.of("message", "Code sent successfully"));
        } catch (Exception e) {
            log.error("Resend code failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @PostMapping("/toggle-mfa")
    public ResponseEntity<?> toggleMfa(@RequestBody Map<String, Boolean> request, Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
            }

            String username = authentication.getName();
            boolean enabled = request.get("enabled");

            mfaService.toggleMfaForUser(username, enabled);

            return ResponseEntity.ok(Map.of("mfaEnabled", enabled, "message", "MFA " + (enabled ? "enabled" : "disabled") + " successfully"));
        } catch (Exception e) {
            log.error("Toggle MFA failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
