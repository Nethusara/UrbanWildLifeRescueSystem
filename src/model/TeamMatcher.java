package model;

import java.util.ArrayList;
import java.util.List;

public class TeamMatcher {

    public List<RescueTeam> findSuitableTeams(Incident incident, List<RescueTeam> teams) {

        List<RescueTeam> suitableTeams = new ArrayList<>();

        for (RescueTeam team : teams) {
            if (team.isAvailable() && team.canHandle(incident)) {
                suitableTeams.add(team);
            }
        }

        return suitableTeams;
    }
}