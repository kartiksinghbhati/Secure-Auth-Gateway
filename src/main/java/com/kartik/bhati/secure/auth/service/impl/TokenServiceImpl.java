package com.kartik.bhati.secure.auth.service.impl;

import com.kartik.bhati.secure.auth.repository.TokenRepository;
import com.kartik.bhati.secure.auth.service.TokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TokenServiceImpl implements TokenService {

    private final TokenRepository tokenRepo;

    @Override
    public boolean isTokenPresentInDB(String token) {
        return tokenRepo.existsByAccessToken(token);
    }
}
