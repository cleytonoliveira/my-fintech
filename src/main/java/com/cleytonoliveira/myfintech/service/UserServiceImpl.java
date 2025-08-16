package com.cleytonoliveira.myfintech.service;

import com.cleytonoliveira.myfintech.dto.UserCreateDTO;
import com.cleytonoliveira.myfintech.entity.User;
import com.cleytonoliveira.myfintech.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public User createUser(UserCreateDTO userDTO) {
        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setCpfCnpj(userDTO.getCpfCnpj());
        user.setUserType(userDTO.getUserType());
        return this.userRepository.save(user);
    }

    @Override
    public List<User> getUserList() {
        return this.userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(UUID id) {
        return this.userRepository.findById(id);
    }
}
