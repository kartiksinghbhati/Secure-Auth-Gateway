package com.kartik.bhati.secure.auth.repository;

import com.kartik.bhati.secure.auth.entity.OAuthSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//@Repository
public interface OAuthSessionRepository extends JpaRepository<OAuthSession, Long> {
    Optional<OAuthSession> findBySessionId(String sessionId);
}

