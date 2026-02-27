package com.muteealjabri.boatbookingapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncryptionConfiguration {

//    @Bean
//    public BCryptPasswordEncoder bCryptPasswordEncoder(){
//        return  new BCryptPasswordEncoder();
//    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        // هذا الـ "مفوض" سيفهم البادئة {bcrypt} ويقوم بالباقي تلقائياً
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
