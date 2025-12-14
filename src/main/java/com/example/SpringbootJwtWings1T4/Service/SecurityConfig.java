package com.example.SpringbootJwtWings1T4.Service;

import com.example.SpringbootJwtWings1T4.Config.AuthEntryPoint;
import com.example.SpringbootJwtWings1T4.Security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    AuthEntryPoint authEntryPoint;

    @Autowired
    AuthenticationProvider authenticationProvider;

    private final String [] WHITE_LIST_URL = {"/login"};

    @Bean
    public SecurityFilterChain defaulFilterChain(HttpSecurity http) throws Exception{

        http.cors(cors->cors.disable())
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests((request) -> request.requestMatchers(WHITE_LIST_URL).permitAll()
                        .requestMatchers(HttpMethod.POST, "/leave/user").hasAuthority("USER")
                        .requestMatchers(HttpMethod.GET, "/leave/user").hasAnyAuthority("USER", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/leave/status").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/leave/{id}").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/leave/comment").hasAuthority("USER")
                        .requestMatchers(HttpMethod.GET, "/leave/days").hasAuthority("ADMIN")
                          .anyRequest().authenticated())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                 .authenticationProvider(authenticationProvider)
                 .exceptionHandling(exp-> exp.authenticationEntryPoint(authEntryPoint));

        return http.build();
    }
}
