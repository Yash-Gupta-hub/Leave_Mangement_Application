package com.example.SpringbootJwtWings1T4.Config;

import com.example.SpringbootJwtWings1T4.Model.Role;
import com.example.SpringbootJwtWings1T4.Model.User;
import com.example.SpringbootJwtWings1T4.Repository.RoleRepo;
import com.example.SpringbootJwtWings1T4.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements ApplicationRunner {

    @Autowired
    RoleRepo roleRepo;

    @Autowired
    UserRepo userRepo;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        Role role1 =  new Role();
        role1.setRoleName("ADMIN");
        Role role2 =  new Role();
        role2.setRoleName("USER");

        //Saving the default roles
        Role SaveRole1 = roleRepo.save(role1);
        Role SaveRole2 =  roleRepo.save(role2);

        //Create a User
        User user1 = new User();
        user1.setEmail("yashg6142@gmail.com");
        user1.setPassword("123");
        user1.setRole(SaveRole1);

        User user2 = new User();
        user2.setEmail("nainsee@gmail.com");
        user2.setPassword("456");
        user2.setRole(SaveRole2);

        User user3 = new User();
        user3.setEmail("ravi@gmail.com");
        user3.setPassword("789");
        user3.setRole(SaveRole2);

        //Saving the default users
        userRepo.save(user1);
        userRepo.save(user2);
        userRepo.save(user3);

    }
}
