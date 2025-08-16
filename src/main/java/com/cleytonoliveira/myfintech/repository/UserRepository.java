package com.cleytonoliveira.myfintech.repository;

import com.cleytonoliveira.myfintech.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByCpfCnpj(String cpfCnpj);
    Optional<User> findByEmail(String email);
}
