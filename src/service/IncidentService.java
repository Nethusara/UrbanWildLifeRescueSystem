package service;

import model.Incident;
import model.TeamMatcher;
import model.RescueTeam;
import exception.InvalidIncidentException;
import filehandler.CSVFileHandler;

import java.util.ArrayList;
import java.util.List;

public class IncidentService {

    private List<Incident> incidents;
    private IncidentValidator validator;

    public IncidentService() {
        incidents = new ArrayList<>();
        validator = new IncidentValidator();
    }
    public String reportIncident(Incident incident)
            throws InvalidIncidentException {

        validator.validateIncident(incident);

        for (Incident existing : incidents) {
            if (existing.getIncidentId().equals(incident.getIncidentId())) {
                throw new InvalidIncidentException("Incident ID already exists.");
            }
        }

        CSVFileHandler fileHandler = new CSVFileHandler();

        if (!fileHandler.saveIncident(incident)) {
            return "Failed to save incident.";
        }

        incidents.add(incident);

        return "Incident reported successfully.";
    }
    public Incident getIncident(String incidentId) {

        for (Incident incident : incidents) {
            if (incident.getIncidentId().equals(incidentId)) {
                return incident;
            }
        }

        return null;
    }


    public void updateIncident(Incident incident) {

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId()
                    .equals(incident.getIncidentId())) {

                incidents.set(i, incident);

                CSVFileHandler fileHandler = new CSVFileHandler();

                if (!fileHandler.updateIncidents(incidents)) {
                    System.out.println("Failed to save incident updates.");
                }

                return;
            }
        }
    }


    public List<Incident> getAllIncidents() {
        return incidents;
    }

    public void processIncidentsConcurrently(List<RescueTeam> teams) {

        TeamMatcher teamMatcher = new TeamMatcher();

        ConcurrentIncidentProcessor processor =
                new ConcurrentIncidentProcessor();

        processor.processIncidents(incidents, teamMatcher, teams);
    }

    public void loadIncidentsFromFile() {

        CSVFileHandler fileHandler = new CSVFileHandler();

        incidents.clear();
        incidents.addAll(fileHandler.loadIncidents());

        System.out.println("Incidents loaded: " + incidents.size());
    }
}