package service;

import model.Incident;
import java.util.ArrayList;
import java.util.List;

public class IncidentService {

    private List<Incident> incidents;

    public IncidentService() {
        incidents = new ArrayList<>();
    }

    public String reportIncident(Incident incident) {

        for (Incident existing : incidents) {
            if (existing.getIncidentId().equals(incident.getIncidentId())) {
                return "Incident ID already exists.";
            }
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
                return;
            }
        }
    }

    public List<Incident> getAllIncidents() {
        return incidents;
    }
}