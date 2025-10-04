package com.crm.crm_backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm.crm_backend.entity.FollowUpTask;
import com.crm.crm_backend.entity.User;
import com.crm.crm_backend.repository.FollowUpTaskRepository;

@Service
public class FollowUpTaskService {

    private static final Logger logger = LoggerFactory.getLogger(FollowUpTaskService.class);

    @Autowired
    private FollowUpTaskRepository repository;

    public FollowUpTask createTask(FollowUpTask task) {
        logger.info("Creating follow-up task: {} for user: {}", task.getTitle(), task.getAssignedTo().getUsername());
        task.setCreatedAt(LocalDateTime.now());
        FollowUpTask savedTask = repository.save(task);
        logger.info("Successfully created follow-up task with ID: {}", savedTask.getId());
        return savedTask;
    }

    public List<FollowUpTask> getTasksForUser(User user) {
        return repository.findByAssignedTo(user);
    }

    public Optional<FollowUpTask> getTask(Long id) {
        return repository.findById(id);
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    public FollowUpTask updateTask(FollowUpTask updatedTask) {
        // You can add null checks or validations here
        return repository.save(updatedTask);
    }
}

