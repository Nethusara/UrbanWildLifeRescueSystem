package model;

public class Incident {

    private String incidentId;
    private Animal animal;
    private String location;
    private boolean immediateDanger;
    private String specialRequirements;
    private String reporterContact;
    private PriorityLevel priority;
    private String status;

    public Incident(String incidentId, Animal animal, String location, boolean immediateDanger, String specialRequirements, String reporterContact) {
        this.incidentId = incidentId;
        this.animal = animal;
        this.location = location;
        this.immediateDanger = immediateDanger;
        this.specialRequirements = specialRequirements;
        this.reporterContact = reporterContact;
        this.status = "Pending";
    }

    public String getIncidentId() {
        return incidentId;
    }

    public Animal getAnimal() {
        return animal;
    }

    public String getLocation() {
        return location;
    }

    public boolean isImmediateDanger() {
        return immediateDanger;
    }

    public String getSpecialRequirements() {
        return specialRequirements;
    }

    public String getReporterContact() {
        return reporterContact;
    }

    public PriorityLevel getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setPriority(PriorityLevel priority) {
        this.priority = priority;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public String getIncidentDetails() {
        return "Incident ID: " + incidentId +
                "\n" + animal.getAnimalDetails() +
                "\nLocation: " + location +
                "\nImmediate Danger: " + immediateDanger +
                "\nSpecial Requirements: " + specialRequirements +
                "\nReporter Contact: " + reporterContact +
                "\nPriority: " + priority +
                "\nStatus: " + status;
    }
}

