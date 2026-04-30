package com.kartik.bhati.secure.auth.controller;

import com.kartik.bhati.secure.auth.entity.CurrentUser;
import com.kartik.bhati.secure.auth.model.PhoneStatusResponse;
import com.kartik.bhati.secure.auth.model.SetPhoneRequest;
import com.kartik.bhati.secure.auth.model.VerifyPhoneRequest;
import com.kartik.bhati.secure.auth.service.MfaService;
import com.kartik.bhati.secure.auth.util.AuthData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

        import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final MfaService mfaService;

    @PostMapping("/set-phone")
    public ResponseEntity<?> setPhoneNumber(@RequestBody SetPhoneRequest request, Authentication authentication) {
        try {
            CurrentUser currentUser = AuthData.getCurrentUser(authentication);
            if (currentUser == null) {
                return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
            }

            mfaService.setPhoneNumberByUsername(currentUser.username(), request.getPhoneNumber());

            return ResponseEntity.ok(Map.of("message", "Phone number set successfully. Verification code sent via SMS."));
        } catch (Exception e) {
            log.error("Set phone number failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/verify-phone")
    public ResponseEntity<?> verifyPhoneNumber(@RequestBody VerifyPhoneRequest request, Authentication authentication) {
        try {
            CurrentUser currentUser = AuthData.getCurrentUser(authentication);
            if (currentUser == null) {
                return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
            }

            boolean verified = mfaService.verifyPhoneNumberByUsername(currentUser.username(), request.getCode());

            if (verified) {
                return ResponseEntity.ok(Map.of("message", "Phone number verified successfully"));
            } else {
                return ResponseEntity.badRequest().body(Map.of("error", "Verification failed"));
            }
        } catch (Exception e) {
            log.error("Phone verification failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/phone-status")
    public ResponseEntity<?> getPhoneStatus(Authentication authentication) {
        try {
            CurrentUser currentUser = AuthData.getCurrentUser(authentication);
            if (currentUser == null) {
                return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
            }

            PhoneStatusResponse response = mfaService.getPhoneStatusByUsername(currentUser.username());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Get phone status failed", e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
