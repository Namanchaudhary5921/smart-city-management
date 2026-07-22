package com.smartcity.controller;

import com.smartcity.domain.Role;
import com.smartcity.domain.User;
import com.smartcity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User Management & Personnel", description = "Endpoints for managing workers, department managers, citizens, and admin users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Get all users in the system")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/workers")
    @Operation(summary = "Get all field workers available for task assignment")
    public ResponseEntity<List<User>> getWorkers() {
        return ResponseEntity.ok(userService.getUsersByRole(Role.ROLE_WORKER));
    }

    @GetMapping("/citizens")
    @Operation(summary = "Get registered citizens")
    public ResponseEntity<List<User>> getCitizens() {
        return ResponseEntity.ok(userService.getUsersByRole(Role.ROLE_CITIZEN));
    }
}
