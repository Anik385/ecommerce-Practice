package com.example.ecommercePractice.config;
//Handles authentication/authorization.

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig { //This class configures security rules for your application. It tells Spring: which endpoints require login, which endpoints are public, what authentication type to use
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
 //This method defines the security filter chain. Think of it like a security checkpoint that checks every request.
        http
                .csrf(csrf -> csrf.disable()) //CSRF = Cross Site Request Forgery protection. Spring enables it by default. For REST APIs, it is often disabled.
                .authorizeHttpRequests(auth ->
                        auth
                                .requestMatchers(
                                        "**/swagger-ui/**",
                                        "/v3/api-docs/**"
                                ).permitAll()
                                .anyRequest().authenticated() //Meaning: All other endpoints require login
                )
                .formLogin(Customizer.withDefaults());
//                .formLogin();   This enables form-based authentication. Spring automatically creates a login page.
//        .formLogin(form -> form.permitAll())
        return http.build();  //This builds the SecurityFilterChain object and activates the security configuration.
    }
}
//Example: JWT security, Login authentication, API protection.

//4️⃣ Authorization Rules
//.authorizeHttpRequests(auth ->
//        auth
//            .requestMatchers(
//                "/swagger-ui/**",
//                "/v3/api-docs/**"
//            ).permitAll()
//            .anyRequest().authenticated()
//)
//
//
//This defines who can access which URL.
//
//Public URLs
/// swagger-ui/**
/// v3/api-docs/**
//
//
//permitAll() means:
//
//Anyone can access these endpoints
//(no login required)
//
//
//This allows Swagger documentation to open.