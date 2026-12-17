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
                !team.getTeamId().matches("[A-Z]{2}\\d{4}")) {
            throw new InvalidTeamException("Invalid Team ID. Use format XX1234 (e.g. TM1234).");
        }

        if (team.getMembers() == null ||
                team.getMembers().trim().isEmpty()) {throw new InvalidTeamException("Team members are required.");
        }

        if (team.getAnimalCategories() == null ||
                team.getAnimalCategories().isEmpty()) {throw new InvalidTeamException("Animal categories are required.");
        }

        for (String category : team.getAnimalCategories()) {
            if (category == null ||
                    !(category.trim().equalsIgnoreCase("Bird") ||
                            category.trim().equalsIgnoreCase("Reptile") ||
                            category.trim().equalsIgnoreCase("Mammal"))) {
                throw new InvalidTeamException("Invalid animal category. Use Bird, Reptile or Mammal.");
            }
        }

        if (team.getSkills() == null || team.getSkills().isEmpty()) {
            throw new InvalidTeamException("Team skills are required.");
        }

        if (team.getEquipment() == null || team.getEquipment().isEmpty()) {
            throw new InvalidTeamException("Team equipment is required.");
        }

        if (team.getBaseLocation() == null ||
                team.getBaseLocation().trim().isEmpty()) {
            throw new InvalidTeamException("Team base location is required.");
        }

        if (team.getMaxCapacity() <= 0) {
            throw new InvalidTeamException(
                    "Team capacity must be greater than zero.");
        }
    }
}
