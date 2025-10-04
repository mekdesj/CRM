package com.crm.crm_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crm.crm_backend.entity.User;

@Repository
public interface UserRepository extends JpaRepository<com.crm.crm_backend.entity.User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User> findByManager_Id(Long managerId);
    List<User> findByRole(String role);

}
