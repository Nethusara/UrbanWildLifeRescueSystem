package model;

public class PriorityAssessment {

    private int priorityScore;

    public int calculatePriority(Incident incident) {

        priorityScore = 0;

        String condition = incident.getAnimal().getCondition();

        if (condition.equalsIgnoreCase("Critical")) {
            priorityScore += 5;
        } else if (condition.equalsIgnoreCase("Injured")) {
            priorityScore += 3;
        } else {
            priorityScore += 1;
        }

        if (incident.isImmediateDanger()) {
            priorityScore += 3;
        }

        if (incident.getAnimal().getNumberOfAnimals() > 1) {
            priorityScore += 2;
        }

        return priorityScore;
    }

    public String determinePriority(int score) {

        if (score >= 8) {
            return "Critical";
        } else if (score >= 6) {
            return "High";
        } else if (score >= 3) {
            return "Medium";
        } else {
            return "Low";
        }
    }
}