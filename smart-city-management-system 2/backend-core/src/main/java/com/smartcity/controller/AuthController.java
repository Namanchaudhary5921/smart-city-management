package com.smartcity.controller;

import com.smartcity.config.JwtTokenProvider;
import com.smartcity.domain.Role;
import com.smartcity.domain.User;
import com.smartcity.dto.AuthDTOs;
import com.smartcity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication & User Access", description = "Endpoints for user login, JWT issuance, and registration")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserService userService;

    public AuthController(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userService = userService;
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user & return JWT token")
    public ResponseEntity<AuthDTOs.AuthResponse> authenticateUser(@Valid @RequestBody AuthDTOs.LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsernameOrEmail(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        User user = userService.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(new AuthDTOs.AuthResponse(
                jwt,
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getRole().name(),
                user.getDepartment()
        ));
    }

    @PostMapping("/register")
    @Operation(summary = "Register new user (Citizen, Worker, Dept Manager, Admin)")
    public ResponseEntity<User> registerUser(@Valid @RequestBody AuthDTOs.RegisterRequest registerRequest) {
        User registeredUser = userService.registerUser(registerRequest);
        return ResponseEntity.ok(registeredUser);
    }

    @GetMapping("/me")
    @Operation(summary = "Get current authenticated user profile")
    public ResponseEntity<User> getCurrentUser(Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        User user = userService.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User profile not found"));
        return ResponseEntity.ok(user);
    }
}
