package com.turkmentranzit.demiryol.data.repository;

import com.turkmentranzit.demiryol.data.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);
    UserEntity findByUserId(String userId);
    UserEntity findByActivationCode(String activationCode);
}
