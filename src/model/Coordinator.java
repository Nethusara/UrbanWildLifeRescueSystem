package model;

import service.AssignmentValidator;
import exception.AssignmentException;

public class Coordinator extends Person {

    private String coordinatorId;
    private AssignmentValidator validator;

    public Coordinator(String name, String contactNumber,
                       String email, String coordinatorId) {

        super(name, contactNumber, email);
        this.coordinatorId = coordinatorId;
        validator = new AssignmentValidator();
    }

    public String getCoordinatorId() {
        return coordinatorId;
    }

    public void assignTeam(Incident incident, RescueTeam team)
            throws AssignmentException {

        validator.validateAssignment(incident, team);

        team.updateWorkload(1);
        incident.updateStatus("Assigned");

        System.out.println("Team " + team.getTeamId()
                + " assigned to incident " + incident.getIncidentId());
    }

    public void viewIncident(Incident incident) {
        System.out.println(incident.getIncidentDetails());
    }
}