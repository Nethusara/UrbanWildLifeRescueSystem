package service;

import exception.InvalidIncidentException;
import model.Incident;

public class IncidentValidator {

    public void validateIncident(Incident incident)
            throws InvalidIncidentException {

        if (incident == null) {
            throw new InvalidIncidentException("Incident cannot be empty.");
        }

        if (incident.getIncidentId() == null ||
                incident.getIncidentId().trim().isEmpty()) {
            throw new InvalidIncidentException("Incident ID is required.");
        }

        if (incident.getLocation() == null ||
                incident.getLocation().trim().isEmpty()) {
            throw new InvalidIncidentException("Incident location is required.");
        }

        if (incident.getAnimal() == null) {
            throw new InvalidIncidentException("Animal information is required.");
        }

        if (incident.getAnimal().getNumberOfAnimals() <= 0) {
            throw new InvalidIncidentException("Number of animals must be greater than zero.");
        }
    }
}