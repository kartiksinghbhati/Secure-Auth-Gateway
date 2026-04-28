package com.kartik.bhati.secure.auth.service;

public interface TokenService {
    boolean isTokenPresentInDB(String token);
}
