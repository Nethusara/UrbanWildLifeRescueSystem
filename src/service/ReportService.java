package service;

import model.Incident;
import java.util.ArrayList;
import java.util.List;

public class ReportService {

    private List<Incident> incidents;

    public ReportService(List<Incident> incidents) {
        this.incidents = incidents;
    }

    public List<Incident> getCompletedIncidents() {

        List<Incident> completed = new ArrayList<>();

        for (Incident incident : incidents) {
            if (incident.getStatus().equalsIgnoreCase("Completed")) {
                completed.add(incident);
            }
        }

        return completed;
    }

    public List<Incident> getPendingIncidents() {

        List<Incident> pending = new ArrayList<>();

        for (Incident incident : incidents) {
            if (incident.getStatus().equalsIgnoreCase("Pending")) {
                pending.add(incident);
            }
        }

        return pending;
    }

    public String generateReport() {

        return "Completed Incidents: " + getCompletedIncidents().size()
                + "\nPending Incidents: " + getPendingIncidents().size();
    }
}