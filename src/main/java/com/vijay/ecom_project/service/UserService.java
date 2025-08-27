package com.vijay.ecom_project.service;

import com.vijay.ecom_project.model.RegisterRequest;
import com.vijay.ecom_project.model.Users;
import com.vijay.ecom_project.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    public Users registerUser(RegisterRequest request){
        if(userRepo.existsByUsername(request.getUsername())){
            throw new RuntimeException("Username already exists");
        }
        if(userRepo.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        return userRepo.save(user);
    }
    public Users findByUsername(String username){
        return userRepo.findByUsername(username).orElse(null);
    }
}
