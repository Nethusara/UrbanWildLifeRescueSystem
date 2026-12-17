
package service;

import model.RescueTeam;
import exception.InvalidTeamException;
import filehandler.CSVFileHandler;

import java.util.ArrayList;
import java.util.List;

public class TeamService {

    private List<RescueTeam> teams;
    private TeamValidator validator;

    public TeamService() {
        teams = new ArrayList<>();
        validator = new TeamValidator();
    }

    public String registerTeam(RescueTeam team)
            throws InvalidTeamException {

        validator.validateTeam(team);

        for (RescueTeam existing : teams) {
            if (existing.getTeamId().equals(team.getTeamId())) {
                throw new InvalidTeamException("Team ID already exists.");
            }
        }

        CSVFileHandler fileHandler = new CSVFileHandler();

        if (!fileHandler.saveTeam(team)) {
            return "Failed to save team.";
        }

        teams.add(team);

        return "Team registered successfully.";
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

                CSVFileHandler fileHandler = new CSVFileHandler();

                if (!fileHandler.updateTeams(teams)) {
                    System.out.println("Failed to save team updates.");
                }

                return;
            }
        }
    }

    public void loadTeamsFromFile() {

        CSVFileHandler fileHandler = new CSVFileHandler();

        teams.clear();
        teams.addAll(fileHandler.loadTeams());

        System.out.println("Rescue teams loaded: " + teams.size());
    }
}
