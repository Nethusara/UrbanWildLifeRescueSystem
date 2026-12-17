package service;

import model.RescueTeam;
import java.util.ArrayList;
import java.util.List;

public class TeamService {

    private List<RescueTeam> teams;

    public TeamService() {
        teams = new ArrayList<>();
    }

    public boolean registerTeam(RescueTeam team) {

        for (RescueTeam existing : teams) {
            if (existing.getTeamId().equals(team.getTeamId())) {
                return false;
            }
        }

        teams.add(team);
        return true;
    }

    public RescueTeam getTeam(String teamId) {

        for (RescueTeam team : teams) {
            if (team.getTeamId().equals(teamId)) {
                return team;
            }
        }

        return null;
    }

    public List<RescueTeam> getAvailableTeams() {

        List<RescueTeam> availableTeams = new ArrayList<>();

        for (RescueTeam team : teams) {
            if (team.isAvailable()) {
                availableTeams.add(team);
            }
        }

        return availableTeams;
    }

    public void updateTeam(RescueTeam team) {
        for (int i = 0; i < teams.size(); i++) {
            if (teams.get(i).getTeamId().equals(team.getTeamId())) {
                teams.set(i, team);
                return;
            }
        }
    }
}