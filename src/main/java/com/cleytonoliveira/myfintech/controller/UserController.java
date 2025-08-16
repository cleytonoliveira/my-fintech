package com.cleytonoliveira.myfintech.controller;

import com.cleytonoliveira.myfintech.dto.UserCreateDTO;
import com.cleytonoliveira.myfintech.dto.UserResponseDTO;
import com.cleytonoliveira.myfintech.entity.User;
import com.cleytonoliveira.myfintech.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserCreateDTO user) {
        User createdUser = this.userService.createUser(user);
        UserResponseDTO createdUserResponse = new UserResponseDTO(
                createdUser.getId().toString(),
                createdUser.getName(),
                createdUser.getCpfCnpj(),
                createdUser.getEmail(),
                createdUser.getUserType().name()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUserResponse);
    }

    @GetMapping
    public ResponseEntity<List<User>> getUserList() {
        return ResponseEntity.ok(this.userService.getUserList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable UUID id) {
        return this.userService.getUserById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
