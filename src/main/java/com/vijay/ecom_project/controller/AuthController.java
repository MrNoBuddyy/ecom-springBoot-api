package com.vijay.ecom_project.controller;

import com.vijay.ecom_project.model.LoginRequest;
import com.vijay.ecom_project.model.RegisterRequest;
import com.vijay.ecom_project.model.Users;
import com.vijay.ecom_project.service.JWTService;
import com.vijay.ecom_project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.tomcat.Jar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@CrossOrigin
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "User registration, login and JWT token management")
public class AuthController {
    @Autowired
    private UserService service;
    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private JWTService jwtService;
    @Operation(summary = "Register a new user", description = "Creates a new user account with encrypted password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "User registered successfully",content =@Content(
                    mediaType = "application/json",schema = @Schema(type = "string"))), @ApiResponse(
                            responseCode = "400",description = "Registration failed - user already exists or invalid " +
            "data",content = @Content(mediaType ="application/json",schema = @Schema(type = "string")))
    })
    @PostMapping("/register")  // This creates /api/auth/register
    public ResponseEntity<?> register(@Parameter(description = "User registration details",required = true) @RequestBody
                                          RegisterRequest request) {
        try {
            Users user = service.registerUser(request);
            return ResponseEntity.ok("User registered successfully with username: " + user.getUsername());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }
    @Operation(summary = "User login", description = "Authenticates user and returns JWT token for API access")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login successful - JWT token returned",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Invalid credentials",
                    content = @Content(mediaType = "application/json", schema = @Schema(type = "string")))
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@Parameter(description = "User login credentials",required = true) @RequestBody LoginRequest request) {
        try {
            Authentication authentication = manager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
            if (authentication.isAuthenticated()) {
                String token = jwtService.generateToken(request.getUsername());
                Map<String, Object>response=new HashMap<>();
                response.put("message", "Login successful");
                response.put("username", request.getUsername());
                response.put("token", token);
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body("Invalid credentials");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Login failed: " + e.getMessage());
        }
    }
}
