package com.crm.crm_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crm.crm_backend.dto.UserDto;
import com.crm.crm_backend.entity.Team;
import com.crm.crm_backend.entity.User;
import com.crm.crm_backend.repository.TeamRepository;
import com.crm.crm_backend.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TeamRepository teamRepository;

    public UserService(UserRepository userRepository, TeamRepository teamRepository) {
        this.userRepository = userRepository;
        this.teamRepository = teamRepository;
    }

    @Transactional
    public void assignUserToManager(Long userId, Long managerId) {
        if (userId.equals(managerId)) {
            throw new IllegalArgumentException("User and manager cannot be the same");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        User manager = userRepository.findById(managerId)
                .orElseThrow(() -> new IllegalArgumentException("Manager not found: " + managerId));

        if (!"MANAGER".equalsIgnoreCase(manager.getRole()) && !"ADMIN".equalsIgnoreCase(manager.getRole())) {
            throw new IllegalArgumentException("Assignee must have MANAGER or ADMIN role");
        }

        user.setManager(manager);
        userRepository.save(user);
    }

    @Transactional
    public void assignUserToManagerByUsername(String userUsername, String managerUsername) {
        if (userUsername.equalsIgnoreCase(managerUsername)) {
            throw new IllegalArgumentException("User and manager cannot be the same");
        }

        User user = userRepository.findByUsername(userUsername)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userUsername));

        User manager = userRepository.findByUsername(managerUsername)
                .orElseThrow(() -> new IllegalArgumentException("Manager not found: " + managerUsername));

        if (!"MANAGER".equalsIgnoreCase(manager.getRole()) && !"ADMIN".equalsIgnoreCase(manager.getRole())) {
            throw new IllegalArgumentException("Assignee must have MANAGER or ADMIN role");
        }

        user.setManager(manager);
        userRepository.save(user);
    }

    @Transactional
    public void assignUsersToManagerByUsername(String managerUsername, List<String> userUsernames) {
        if (userUsernames == null || userUsernames.isEmpty()) {
            throw new IllegalArgumentException("User list cannot be empty");
        }

        User manager = userRepository.findByUsername(managerUsername)
                .orElseThrow(() -> new IllegalArgumentException("Manager not found: " + managerUsername));

        if (!"MANAGER".equalsIgnoreCase(manager.getRole()) && !"ADMIN".equalsIgnoreCase(manager.getRole())) {
            throw new IllegalArgumentException("Assignee must have MANAGER or ADMIN role");
        }

        List<User> users = userUsernames.stream()
                .map(username -> userRepository.findByUsername(username)
                        .orElseThrow(() -> new IllegalArgumentException("User not found: " + username)))
                .collect(Collectors.toList());

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(managerUsername)) {
                throw new IllegalArgumentException("User and manager cannot be the same");
            }
            user.setManager(manager);
        }

        userRepository.saveAll(users);
    }

    @Transactional
    public void createTeam(String managerUsername, List<String> userUsernames, String teamName, String description) {
        if (teamName == null || teamName.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }

        User manager = userRepository.findByUsername(managerUsername)
                .orElseThrow(() -> new IllegalArgumentException("Manager not found: " + managerUsername));

        if (!"MANAGER".equalsIgnoreCase(manager.getRole()) && !"ADMIN".equalsIgnoreCase(manager.getRole())) {
            throw new IllegalArgumentException("Assignee must have MANAGER or ADMIN role");
        }

        String trimmedName = teamName.trim();

        if (teamRepository.findByName(trimmedName).isPresent()) {
            throw new IllegalArgumentException("Team name already exists");
        }

        Team team = new Team();
        team.setName(trimmedName);
        team.setDescription(description);
        team.setManager(manager);
        team = teamRepository.save(team);

        // Assign manager to this team as well
        manager.setTeam(team);
        userRepository.save(manager);

        if (userUsernames != null && !userUsernames.isEmpty()) {
            List<User> users = userUsernames.stream()
                .map(username -> userRepository.findByUsername(username)
                    .orElseThrow(() -> new IllegalArgumentException("User not found: " + username)))
                .collect(Collectors.toList());

            for (User user : users) {
                if (user.getUsername().equalsIgnoreCase(managerUsername)) {
                    throw new IllegalArgumentException("User and manager cannot be the same");
                }
                user.setManager(manager);
                user.setTeam(team);
            }
            userRepository.saveAll(users);
        }
    }

    /**
     * Get all users as DTOs to avoid circular reference issues
     */
    @Transactional(readOnly = true)
    public List<UserDto> getAllUsersAsDto() {
        return userRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get users by role as DTOs
     */
    @Transactional(readOnly = true)
    public List<UserDto> getUsersByRoleAsDto(String role) {
        return userRepository.findByRole(role).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Convert User entity to UserDto
     */
    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setTeamName(user.getTeamName());
        
        // Set manager information if exists
        if (user.getManager() != null) {
            dto.setManagerId(user.getManager().getId());
            dto.setManagerName(user.getManager().getUsername());
        }
        
        // Set team information if exists
        if (user.getTeam() != null) {
            dto.setTeamId(user.getTeam().getId());
            dto.setTeamDescription(user.getTeam().getDescription());
        }
        
        return dto;
    }
}


