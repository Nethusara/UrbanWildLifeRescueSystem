package service;

import model.Incident;
import model.RescueTeam;
import model.TeamMatcher;
import java.util.List;

public class IncidentProcessingTask implements Runnable {

    private Incident incident;
    private TeamMatcher teamMatcher;
    private List<RescueTeam> teams;

    public IncidentProcessingTask(Incident incident,
                                  TeamMatcher teamMatcher,
                                  List<RescueTeam> teams) {
        this.incident = incident;
        this.teamMatcher = teamMatcher;
        this.teams = teams;
    }

    @Override
    public void run() {

        List<RescueTeam> suitableTeams =
                teamMatcher.findSuitableTeams(incident, teams);

        System.out.println(
                "Incident " + incident.getIncidentId()
                        + " - Suitable teams found: " + suitableTeams.size()
        );
    }
}