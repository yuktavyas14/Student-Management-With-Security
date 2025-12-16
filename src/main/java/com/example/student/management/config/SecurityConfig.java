package com.example.student.management.config;

import com.example.student.management.JavaAuthFilter.AuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
// this two line means we have some rules (This file has security rules)
public class SecurityConfig {
    // this file is SecurityConfig (School rule book) load first time when app start
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
        // password is not in readable format
    }

    // this is the security guard who checks username password
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // this bean mean we have a list of valid student (UserDetailsService (Student list))
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("yukta").password(passwordEncoder().encode("yuktavyas12345"))
                .roles("NORMAL").build();
        // this InMemoryUserDetailsManager mean Student is stored in memory (not database)
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
        manager.createUser(user);
        return manager;
    }


    //Security rules (VERY IMPORTANT)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthFilter authFilter) throws Exception {
//        http
//                .csrf(cs -> cs.disable())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/login").permitAll()
//                        .anyRequest().authenticated()
//                )
//                .formLogin(form -> form
//                        .permitAll()
//                        .defaultSuccessUrl("/home/normal", true)
//                )
//                .logout(logout -> logout.permitAll());
//
//        return http.build();

        //Disable CSRF because:
        //We are using JWT
        //Not browser forms

        //session stateless means No server memory
        //JWT handles everything
        // /auth/login → anyone can come
        //Everything else → needs JWT token
        http
                .csrf(cs -> cs.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/login").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }



}
