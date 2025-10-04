package com.crm.crm_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crm.crm_backend.entity.Team;
import com.crm.crm_backend.repository.TeamRepository;

@Service
public class TeamService {

    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Transactional(readOnly = true)
    public List<Team> listTeams() {
        return teamRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Team getTeam(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Team not found: " + id));
    }

    @Transactional
    public Team updateTeam(Long id, String name, String description) {
        Team team = getTeam(id);
        if (name != null && !name.trim().isEmpty()) {
            team.setName(name.trim());
        }
        team.setDescription(description);
        return teamRepository.save(team);
    }

    @Transactional
    public void deleteTeam(Long id) {
        if (!teamRepository.existsById(id)) {
            throw new IllegalArgumentException("Team not found: " + id);
        }
        teamRepository.deleteById(id);
    }
}


