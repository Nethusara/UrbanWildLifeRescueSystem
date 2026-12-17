package service;

import exception.AssignmentException;
import model.Incident;
import model.RescueTeam;

public class AssignmentValidator {

    public void validateAssignment(Incident incident, RescueTeam team)
            throws AssignmentException {

        if (incident == null || team == null) {
            throw new AssignmentException("Incident and team are required.");
        }

        if (!team.isAvailable()) {
            throw new AssignmentException("Rescue team is not available.");
        }

        if (!team.canHandle(incident)) {
            throw new AssignmentException("Rescue team cannot handle this animal.");
        }

        if (incident.getStatus().equalsIgnoreCase("Completed")) {
            throw new AssignmentException("Completed incidents cannot be assigned.");
        }
    }
}