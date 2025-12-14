package com.example.SpringbootJwtWings1T4.Service;


import com.example.SpringbootJwtWings1T4.Model.LoginRequest;
import com.example.SpringbootJwtWings1T4.Model.LoginResponse;
import com.example.SpringbootJwtWings1T4.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    Userservice userservice;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    AuthenticationProvider authenticationProvider;

    public ResponseEntity<Object> loginUser(LoginRequest loginRequest){

        try {
            UserDetails userDetails = userservice.loadUserByUsername(loginRequest.getUsername());
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
            authenticationProvider.authenticate(authenticationToken);

            String token = jwtUtil.generateToken(userDetails);
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setJwt(token);

            return ResponseEntity.status(HttpStatus.OK).body(loginResponse);
        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User did not found");
        }
    }
}
