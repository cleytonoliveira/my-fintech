package com.cleytonoliveira.myfintech.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponseDTO {
    private final String id;
    private final String name;
    private final String cpfCnpj;
    private final String email;
    private final String userType;
}
