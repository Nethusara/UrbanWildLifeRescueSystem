package model;

public class Reporter extends Person {

    private String reporterType;

    public Reporter(String name, String contactNumber, String email, String reporterType) {

        super(name, contactNumber, email);
        this.reporterType = reporterType;
    }

    public String getReporterType() {
        return reporterType;
    }

    public void submitIncident(Incident incident) {
        System.out.println("Incident submitted: " + incident.getIncidentId());
    }

    public void receiveConfirmation(String incidentId) {
        System.out.println("Incident " + incidentId + " has been received.");
    }
}