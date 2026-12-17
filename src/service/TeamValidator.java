package service;

import exception.InvalidTeamException;
import model.RescueTeam;

public class TeamValidator {

    public void validateTeam(RescueTeam team)
            throws InvalidTeamException {

        if (team == null) {
            throw new InvalidTeamException("Team cannot be empty.");
        }

        if (team.getTeamId() == null ||
                team.getTeamId().trim().isEmpty()) {
            throw new InvalidTeamException("Team ID is required.");
        }

        if (team.getMembers() == null ||
                team.getMembers().trim().isEmpty()) {
            throw new InvalidTeamException("Team members are required.");
        }

        if (team.getAnimalCategories().isEmpty()) {
            throw new InvalidTeamException("Animal categories are required.");
        }

        if (team.getMaxCapacity() <= 0) {
            throw new InvalidTeamException("Team capacity must be greater than zero.");
        }
    }
}