package com.kartik.bhati.secure.auth.entity;

import com.kartik.bhati.secure.auth.enums.MfaCodeType;
import com.kartik.bhati.secure.auth.enums.MfaDeliveryMethod;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "mfa_codes", indexes = {
        @Index(columnList = "userId"),
        @Index(columnList = "expiresAt")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MfaCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, length = 6)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private MfaCodeType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private MfaDeliveryMethod deliveryMethod = MfaDeliveryMethod.EMAIL;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    private boolean verified = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
