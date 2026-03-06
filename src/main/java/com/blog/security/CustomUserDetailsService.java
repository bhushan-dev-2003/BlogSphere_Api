package com.blog.security;
 
import java.util.Collections;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.blog.entity.User;
 import com.blog.reprository.UserReprository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserReprository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) 
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> 
                        new UsernameNotFoundException("User not found"));
		return  user;
 
    }
}


