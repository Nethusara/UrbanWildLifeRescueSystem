package service;

import model.Incident;
import model.RescueTeam;
import model.TeamMatcher;
import java.util.List;

public class ConcurrentIncidentProcessor {

    public void processIncidents(List<Incident> incidents,
                                 TeamMatcher teamMatcher,
                                 List<RescueTeam> teams) {

        for (Incident incident : incidents) {

            IncidentProcessingTask task =
                    new IncidentProcessingTask(incident, teamMatcher, teams);

            Thread thread = new Thread(task);
            thread.start();
        }
    }
}