package com.kartik.bhati.secure.auth.model;

import com.kartik.bhati.secure.auth.enums.AuthEnum;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class AuthType {

    private AuthEnum type;
}
