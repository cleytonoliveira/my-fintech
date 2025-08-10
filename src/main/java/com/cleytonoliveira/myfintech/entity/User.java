package com.cleytonoliveira.myfintech.entity;

import com.cleytonoliveira.myfintech.entity.enums.UserStatus;
import com.cleytonoliveira.myfintech.entity.enums.UserType;

import jakarta.persistence.*;
import java.util.UUID;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = {"password"})
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "UUID")
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    @Size(max = 14, message = "CPF/CNPJ must be less than or equal to 14 characters")
    @Column(name = "cpf_cnpj", nullable = false, unique = true, length = 14)
    private String cpfCnpj;

    @Email(message = "Invalid email format")
    @Size(max = 254, message = "Email must be less than or equal to 254 characters")
    @Column(nullable = false, unique = true, length = 254)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "user_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserType userType;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_status", nullable = false)
    private UserStatus userStatus;
}
