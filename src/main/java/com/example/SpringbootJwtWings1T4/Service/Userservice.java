package com.example.SpringbootJwtWings1T4.Service;

import com.example.SpringbootJwtWings1T4.Model.User;
import com.example.SpringbootJwtWings1T4.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class Userservice implements UserDetailsService  {

    @Autowired
    UserRepo userRepo;

    @Override
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByEmail(username).orElseThrow(()->new UsernameNotFoundException("User Does Not Exist"));
    }
}
