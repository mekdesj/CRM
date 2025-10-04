package com.crm.crm_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crm.crm_backend.dto.AssignManagerRequest;
import com.crm.crm_backend.dto.AssignUserRequest;
import com.crm.crm_backend.dto.TeamCreateRequest;
import com.crm.crm_backend.service.UserService;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/assign-manager")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assignManager(@RequestBody AssignManagerRequest request) {
        userService.assignUserToManagerByUsername(request.getUserUsername(), request.getManagerUsername());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{managerUsername}/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assignUser(@PathVariable String managerUsername, @RequestBody AssignUserRequest request) {
        userService.assignUserToManagerByUsername(request.getUsername(), managerUsername);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create-team")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createTeam(@RequestBody TeamCreateRequest request) {
        userService.createTeam(request.getManagerUsername(), request.getUserUsernames(), request.getTeamName(), request.getDescription());
        return ResponseEntity.status(201).body("created succcesfully");
    }
}


