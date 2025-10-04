package com.crm.crm_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crm.crm_backend.dto.UserDto;
import com.crm.crm_backend.service.UserService;

@RestController
@RequestMapping("/users")
public class TestController {

    @Autowired
    private UserService userService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<List<UserDto>> getAllUsers(@RequestParam(required = false) String role) {
        List<UserDto> users;
        
        if (role != null && !role.trim().isEmpty()) {
            // Remove ROLE_ prefix if present
            String cleanRole = role.replace("ROLE_", "");
            users = userService.getUsersByRoleAsDto(cleanRole);
        } else {
            users = userService.getAllUsersAsDto();
        }
        
        return ResponseEntity.ok(users);
    }



    @RestController
    @RequestMapping("/admin")
    @SuppressWarnings("unused")
    static class AdminController {

        @GetMapping("/dashboard")
        public ResponseEntity<String> getAdminData() {
            return ResponseEntity.ok("Welcome Admin 🚀");
        }
    }

    @RestController
    @RequestMapping("/manager")
    @SuppressWarnings("unused")
    static class ManagerController {

        @GetMapping("/dashboard")
        public ResponseEntity<String> getManagerData() {
            return ResponseEntity.ok("Welcome Manager 🛠️");
        }
    }
}