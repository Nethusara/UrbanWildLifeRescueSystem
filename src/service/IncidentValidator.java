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
                !incident.getIncidentId().matches("[A-Z]{2}\\d{4}")) {
            throw new InvalidIncidentException("Invalid Incident ID. Use format XX1234 (e.g. IN1234).");
        }

        if (incident.getLocation() == null ||
                incident.getLocation().trim().isEmpty()) {
            throw new InvalidIncidentException("Incident location is required.");
        }

        if (incident.getAnimal() == null) {
            throw new InvalidIncidentException("Animal information is required.");
        }

        String animalType = incident.getAnimal().getAnimalType();

        if (animalType == null ||
                !(animalType.equalsIgnoreCase("Bird") ||
                        animalType.equalsIgnoreCase("Reptile") ||
                        animalType.equalsIgnoreCase("Mammal"))) {
            throw new InvalidIncidentException("Animal type must be Bird, Reptile or Mammal.");
        }

        String condition = incident.getAnimal().getCondition();

        if (condition == null ||
                !(condition.equalsIgnoreCase("Injured") ||
                        condition.equalsIgnoreCase("Trapped") ||
                        condition.equalsIgnoreCase("Displaced") ||
                        condition.equalsIgnoreCase("Abandoned"))) {throw new InvalidIncidentException("Invalid animal condition.");
        }

        if (incident.getAnimal().getSpecies() == null ||
                incident.getAnimal().getSpecies().trim().isEmpty()) {throw new InvalidIncidentException("Animal species is required.");
        }

        if (incident.getAnimal().getNumberOfAnimals() <= 0) {throw new InvalidIncidentException( "Number of animals must be greater than zero.");
        }

        if (incident.getReporterContact() == null ||
                incident.getReporterContact().trim().isEmpty()) {throw new InvalidIncidentException("Reporter contact details are required.");
        }

        if (incident.getPriority() == null ||
                incident.getPriority().getLevelName() == null ||
                incident.getPriority().getLevelName().trim().isEmpty()) {
            throw new InvalidIncidentException("Incident priority information is required.");
        }
    }
}
