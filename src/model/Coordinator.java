package model;

public class Coordinator extends Person {

    private String coordinatorId;

    public Coordinator(String name, String contactNumber, String email, String coordinatorId) {

        super(name, contactNumber, email);
        this.coordinatorId = coordinatorId;
    }

    public String getCoordinatorId() {
        return coordinatorId;
    }

    public void assignTeam(Incident incident, RescueTeam team) {
        incident.updateStatus("Assigned");
        team.updateWorkload(1);
        System.out.println("Team " + team.getTeamId()
                + " assigned to incident " + incident.getIncidentId());
    }

    public void viewIncident(Incident incident) {
        System.out.println(incident.getIncidentDetails());
    }
}