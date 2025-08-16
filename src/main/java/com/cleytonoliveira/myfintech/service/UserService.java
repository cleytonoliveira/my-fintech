package com.cleytonoliveira.myfintech.service;

import com.cleytonoliveira.myfintech.dto.UserCreateDTO;
import com.cleytonoliveira.myfintech.entity.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    User createUser(UserCreateDTO user);
    List<User> getUserList();
    Optional<User> getUserById(UUID id);
}
