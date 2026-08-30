package com.example.slackpush.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {
private final UserDetailsService userDetailsService;

    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();

    }

    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider auth=new DaoAuthenticationProvider();

        auth.setPasswordEncoder(passwordEncoder());
        auth.setUserDetailsPasswordService(userDetailsServer);
        return auth;

    }
}
