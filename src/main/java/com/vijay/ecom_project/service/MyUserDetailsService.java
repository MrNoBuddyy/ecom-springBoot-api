package com.vijay.ecom_project.service;

import com.vijay.ecom_project.model.UserPrincipal;
import com.vijay.ecom_project.model.Users;
import com.vijay.ecom_project.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User Nor Found: "+username));
        return new UserPrincipal(user);
    }
}
