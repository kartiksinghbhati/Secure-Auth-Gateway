package com.kartik.bhati.secure.auth.service;

import com.kartik.bhati.secure.auth.entity.User;
import com.kartik.bhati.secure.auth.enums.MfaCodeType;
import com.kartik.bhati.secure.auth.enums.MfaDeliveryMethod;
import com.kartik.bhati.secure.auth.model.AuthResponse;
import com.kartik.bhati.secure.auth.model.PhoneStatusResponse;

public interface MfaService {
    void generateAndSendCode(Long userId, MfaCodeType type);

    void generateAndSendCode(Long userId, MfaCodeType type, MfaDeliveryMethod method);

    void generateAndSendCodeWithUser(User user, MfaCodeType type);

    boolean verifyCode(Long userId, String code, MfaCodeType type);

    boolean verifyEmailAndActivate(Long userId, String code);

    AuthResponse verifyMfaAndGenerateTokens(Long userId, String code);

    void toggleMfaForUser(String username, boolean enabled);

    void resendCode(Long userId, MfaCodeType type);

    void toggleMfa(Long userId, boolean enabled);

    void cleanupExpiredCodes();

    void setPhoneNumber(Long userId, String phoneNumber);

    boolean verifyPhoneNumber(Long userId, String code);

    void setPhoneNumberByUsername(String username, String phoneNumber);

    boolean verifyPhoneNumberByUsername(String username, String code);

    PhoneStatusResponse getPhoneStatusByUsername(String username);
}
