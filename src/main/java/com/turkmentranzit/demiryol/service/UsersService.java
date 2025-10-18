package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.UserEntity;
import com.turkmentranzit.demiryol.shared.UserDto;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UsersService extends UserDetailsService {
    UserDto create(UserDto userDto);
    UserDto update(String userId, UserDto userDto);
    boolean activateUser(String code);
    UserDto getUserDetailsByEmail(String email);
    UserDto getUserByUserId(String userId);
    List<UserDto> getAllUsers();
    boolean isUserEmailExist(String email);
    void save(UserEntity user);
}
