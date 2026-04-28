package com.kartik.bhati.secure.auth.service;

import com.kartik.bhati.secure.auth.entity.User;
import com.kartik.bhati.secure.auth.enums.AuthEnum;
import com.kartik.bhati.secure.auth.model.AuthResponse;
import com.kartik.bhati.secure.auth.model.ChangePasswordRequest;
import com.kartik.bhati.secure.auth.model.LoginRequest;
import com.kartik.bhati.secure.auth.model.RegisterRequest;

public interface AuthService {
    User register(RegisterRequest req);

    AuthResponse login(LoginRequest req);

    AuthResponse refresh(String refreshToken);

    User findByUsername(String username);

    void changePassword(ChangePasswordRequest request);

    AuthEnum getAuthType();

    void forgotPassword(String email);

    void resetPassword(String email, String code, String newPassword);
}
