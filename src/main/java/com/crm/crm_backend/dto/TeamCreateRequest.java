package com.crm.crm_backend.dto;

import java.util.List;

public class TeamCreateRequest {
    private String managerUsername;
    private List<String> userUsernames;
    private String teamName;
    private String description;

    public String getManagerUsername() {
        return managerUsername;
    }

    public void setManagerUsername(String managerUsername) {
        this.managerUsername = managerUsername;
    }

    public List<String> getUserUsernames() {
        return userUsernames;
    }

    public void setUserUsernames(List<String> userUsernames) {
        this.userUsernames = userUsernames;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}


