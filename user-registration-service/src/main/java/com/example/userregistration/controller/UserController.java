package com.example.userregistration.controller;


import com.example.userregistration.component.JwtUtil;
import com.example.userregistration.dto.JwtResponse;
import com.example.userregistration.dto.LoginRequest;
import com.example.userregistration.entity.User;
import com.example.userregistration.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

   /* @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User u){
        userService.createUser(u);
        return ResponseEntity.ok(u);
    }*/

    @PostMapping ("/signup")
    public ResponseEntity<String> createUser(@Valid @RequestBody User u){
        User createdUser=userService.createUser(u);
        return ResponseEntity.status(HttpStatus.CREATED).body("User Registered successfully with mobile num"+createdUser.getMobileNum());
    }

    @PostMapping ("/login")
    public ResponseEntity<?> getUser(@RequestBody LoginRequest loginRequest){
            User user = userService.validateUser(loginRequest.getMobileNum(), loginRequest.getPassword());
            String token = jwtUtil.generateToken(loginRequest.getMobileNum());
            return ResponseEntity.ok(new JwtResponse(token));
    }

}
