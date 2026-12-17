
package service;

import model.Incident;
import model.RescueReport;
import filehandler.CSVFileHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

        int completedCount = getCompletedIncidents().size();
        int pendingCount = getPendingIncidents().size();

        String reportContent =
                "Completed Incidents: " + completedCount
                        + "\nPending Incidents: " + pendingCount;

        RescueReport report = new RescueReport(
                UUID.randomUUID().toString(),
                completedCount,
                pendingCount,
                reportContent
        );

        CSVFileHandler fileHandler = new CSVFileHandler();

        if (fileHandler.saveReport(report)) {
            return reportContent + "\nReport saved successfully.";
        }

        return reportContent + "\nFailed to save report.";
    }
}
