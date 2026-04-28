package com.kartik.bhati.secure.auth.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ChangePasswordRequest {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String currentPassword;

    @NotBlank @Size(min = 8, message = "password must be at least 8 characters")
    private String newPassword;
}
