package com.postmanagement.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class CustomUserDetailService implements UserDetailsService {


    private final UserService userService;

    public CustomUserDetailService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        com.postmanagement.model.User userInDB = this.userService.findUserByEmail(username);

        if(userInDB == null){
            throw new UsernameNotFoundException("Không tìm thấy người dùng");
        }

        return new User(
                userInDB.getEmail(),
                userInDB.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + userInDB.getRole()))
        );
    }
}
