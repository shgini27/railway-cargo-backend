package com.turkmentranzit.demiryol.ui.controller;

import com.turkmentranzit.demiryol.data.UserEntity;
import com.turkmentranzit.demiryol.service.UsersService;
import com.turkmentranzit.demiryol.ui.model.UserModel;
import com.turkmentranzit.demiryol.ui.model.UserResponseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {
    private final UsersService usersService;

    @Autowired
    public AuthController(UsersService usersService){
        this.usersService = usersService;
    }

    @GetMapping(value = "/auth/user", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<UserModel> getUser(@AuthenticationPrincipal UserEntity userEntity) {

        UserResponseModel user = new UserResponseModel();
        user.setEmail(userEntity.getEmail());
        user.setFirstName(userEntity.getFirstName());
        user.setUserId(userEntity.getUserId());
        user.setActive(userEntity.isActive());
        user.setRoles(userEntity.getRoles());

        UserModel userModel = new UserModel();
        userModel.setUser(user);
        userModel.setAuthorities(userEntity.getRoles());

        return ResponseEntity.status(HttpStatus.OK).body(userModel);
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<?> logoutUser(){
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping(value = "/activate/{code}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<Boolean> activateUserAccount(@PathVariable String code){
        boolean isActivated = usersService.activateUser(code);
        return ResponseEntity.status(HttpStatus.OK).body(isActivated);
    }
}
