package com.turkmentranzit.demiryol.ui.model;



import com.turkmentranzit.demiryol.data.Role;

import java.util.Set;

public class UserModel {
    private UserResponseModel user;
    private Set<Role> authorities;

    public UserModel() {
    }

    public UserModel(UserResponseModel user, Set<Role> authorities) {
        this.user = user;
        this.authorities = authorities;
    }

    public UserResponseModel getUser() {
        return user;
    }

    public void setUser(UserResponseModel user) {
        this.user = user;
    }

    public Set<Role> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(Set<Role> authorities) {
        this.authorities = authorities;
    }
}
