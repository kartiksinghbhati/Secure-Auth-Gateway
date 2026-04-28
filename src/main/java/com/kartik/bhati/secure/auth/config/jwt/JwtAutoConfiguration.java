package com.kartik.bhati.secure.auth.config.jwt;

import com.kartik.bhati.secure.auth.filter.JwtAuthFilter;
import com.kartik.bhati.secure.auth.jwt.JwtTokenProvider;
import com.kartik.bhati.secure.auth.repository.RoleRepository;
import com.kartik.bhati.secure.auth.repository.TokenRepository;
import com.kartik.bhati.secure.auth.repository.UserRepository;
import com.kartik.bhati.secure.auth.service.AuthService;
import com.kartik.bhati.secure.auth.service.MfaService;
import com.kartik.bhati.secure.auth.service.TokenService;
import com.kartik.bhati.secure.auth.service.impl.AuthServiceImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(SecurityProperties.class)
public class JwtAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public JwtTokenProvider jwtTokenProvider(SecurityProperties props, UserRepository userRepository) {
        return new JwtTokenProvider(props, userRepository);
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtAuthFilter jwtAuthFilter(JwtTokenProvider provider, TokenService tokenService, SecurityProperties props) {
        return new JwtAuthFilter(provider, tokenService, props);
    }

    @Bean
    @ConditionalOnMissingBean
    public AuthService authService(UserRepository userRepo, TokenRepository tokenRepo, PasswordEncoder encoder, RoleRepository roleRepository, MfaService mfaService, JwtTokenProvider tokenProvider) {
        return new AuthServiceImpl(userRepo, tokenRepo, encoder, roleRepository, mfaService, tokenProvider);
    }
}
