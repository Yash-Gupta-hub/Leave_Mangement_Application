package com.example.SpringbootJwtWings1T4.Controller;

import com.example.SpringbootJwtWings1T4.Model.LoginRequest;
import com.example.SpringbootJwtWings1T4.Model.LoginResponse;
import com.example.SpringbootJwtWings1T4.Service.LoginService;
import com.example.SpringbootJwtWings1T4.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {

    @Autowired
    LoginService loginService;

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<Object> LoginUser(@RequestBody LoginRequest loginRequest){

         return loginService.loginUser(loginRequest);
    }


}
