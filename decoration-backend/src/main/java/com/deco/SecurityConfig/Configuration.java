package com.deco.SecurityConfig;

import org.springframework.context.annotation.Bean;

public class Configuration {

    @Bean
    public org.springframework.security.crypto.password.PasswordEncoder passwordEncoder() {
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }

}
