package com.example.userregistration.service;

import com.example.userregistration.dao.UserRepository;
import com.example.userregistration.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(User user){
        user.setUserPassword(passwordEncoder.encode(user.getUserPassword()));
        return userRepo.save(user);
    }

    public User validateUser(String mobileNum, String password){
       User u= userRepo.findByMobileNum(mobileNum);
       if(u!=null && passwordEncoder.matches(password,u.getUserPassword())){
           return u;
       }
       throw new RuntimeException("Invalid Credentials");
    }
}
