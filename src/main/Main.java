package main;

import java.util.Scanner;
import java.util.Arrays;
import java.util.List;

import service.IncidentService;
import service.TeamService;
import service.ReportService;

import model.Animal;
import model.Incident;
import model.RescueTeam;
import model.Coordinator;
import model.PriorityAssessment;
import model.PriorityLevel;

import exception.InvalidIncidentException;
import exception.InvalidTeamException;
import exception.AssignmentException;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        IncidentService incidentService = new IncidentService();
        TeamService teamService = new TeamService();

        incidentService.loadIncidentsFromFile();
        teamService.loadTeamsFromFile();

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" URBAN WILDLIFE RESCUE SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Report Wildlife Incident");
            System.out.println("2. Register Rescue Team");
            System.out.println("3. View Incidents");
            System.out.println("4. View Rescue Teams");
            System.out.println("5. Assign Rescue Team");
            System.out.println("6. Update Incident Status");
            System.out.println("7. Generate Rescue Report");
            System.out.println("8. Exit");

            choice = readNumber("Enter your choice: ");

            switch (choice) {

                case 1:
                    reportIncident(incidentService);
                    break;

                case 2:
                    registerTeam(teamService);
                    break;

                case 3:
                    viewIncidents(incidentService);
                    break;

                case 4:
                    viewTeams(teamService);
                    break;

                case 5:
                    assignTeam(incidentService, teamService);
                    break;

                case 6:
                    updateIncidentStatus(incidentService);
                    break;

                case 7:
                    ReportService reportService =
                            new ReportService(incidentService.getAllIncidents());

                    System.out.println(reportService.generateReport());
                    break;

                case 8:
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-8.");
            }

        } while (choice != 8);

        scanner.close();
    }

    private static int readNumber(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readRequired(String message) {

        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field is required.");
        }
    }

    private static String selectAnimalType() {

        System.out.println("\nSelect Animal Type:");
        System.out.println("1. Bird");
        System.out.println("2. Reptile");
        System.out.println("3. Mammal");

        while (true) {
            int choice = readNumber("Enter choice: ");

            switch (choice) {
                case 1: return "Bird";
                case 2: return "Reptile";
                case 3: return "Mammal";
                default:
                    System.out.println("Select 1, 2 or 3.");
            }
        }
    }

    private static String selectCondition() {

        System.out.println("\nSelect Animal Condition:");
        System.out.println("1. Injured");
        System.out.println("2. Trapped");
        System.out.println("3. Displaced");
        System.out.println("4. Abandoned");

        while (true) {
            int choice = readNumber("Enter choice: ");

            switch (choice) {
                case 1: return "Injured";
                case 2: return "Trapped";
                case 3: return "Displaced";
                case 4: return "Abandoned";
                default:
                    System.out.println("Select 1-4.");
            }
        }
    }

    private static boolean selectDanger() {

        System.out.println("\nIs the animal in immediate danger?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        while (true) {
            int choice = readNumber("Enter choice: ");

            if (choice == 1) return true;
            if (choice == 2) return false;

            System.out.println("Select 1 or 2.");
        }
    }


    private static String selectRequirement() {

        System.out.println("\nSelect Special Requirements:");
        System.out.println("1. Climbing equipment");
        System.out.println("2. Animal carrier");
        System.out.println("3. Protective gloves");
        System.out.println("4. First aid kit");
        System.out.println("5. None");

        System.out.println("You can select multiple options (e.g. 1,3).");

        while (true) {
            String input = readRequired("Enter choices: ");

            if (input.equals("5")) {
                return "";
            }

            List<String> requirements = new java.util.ArrayList<>();
            boolean valid = true;

            for (String item : input.split(",")) {
                switch (item.trim()) {
                    case "1":
                        requirements.add("Climbing equipment");
                        break;
                    case "2":
                        requirements.add("Animal carrier");
                        break;
                    case "3":
                        requirements.add("Protective gloves");
                        break;
                    case "4":
                        requirements.add("First aid kit");
                        break;
                    default:
                        valid = false;
                        break;
                }
            }

            if (valid && !requirements.isEmpty()) {
                return String.join(", ", requirements);
            }

            System.out.println("Invalid selection. Choose options 1-5.");
        }
    }


    private static List<String> selectAnimalCategories() {

        System.out.println("\nSelect Animal Categories:");
        System.out.println("1. Bird");
        System.out.println("2. Reptile");
        System.out.println("3. Mammal");
        System.out.println("Enter multiple choices separated by commas (e.g. 1,3).");

        while (true) {
            String input = readRequired("Enter choices: ");
            List<String> categories = new java.util.ArrayList<>();
            boolean valid = true;

            for (String item : input.split(",")) {
                switch (item.trim()) {
                    case "1": categories.add("Bird"); break;
                    case "2": categories.add("Reptile"); break;
                    case "3": categories.add("Mammal"); break;
                    default: valid = false; break;
                }
            }

            if (valid && !categories.isEmpty()) {
                return categories;
            }

            System.out.println("Invalid selection. Use 1, 2 or 3.");
        }
    }

    private static List<String> readList(String title, String[] options) {

        System.out.println("\n" + title);

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        System.out.println("Enter multiple choices separated by commas (e.g. 1,2).");

        while (true) {
            String input = readRequired("Enter choices: ");
            List<String> selected = new java.util.ArrayList<>();
            boolean valid = true;

            for (String item : input.split(",")) {
                try {
                    int choice = Integer.parseInt(item.trim());

                    if (choice < 1 || choice > options.length) {
                        valid = false;
                    } else {
                        selected.add(options[choice - 1]);
                    }
                } catch (NumberFormatException e) {
                    valid = false;
                }
            }

            if (valid && !selected.isEmpty()) {
                return selected;
            }

            System.out.println("Invalid selection. Try again.");
        }
    }

    private static void reportIncident(IncidentService incidentService) {

        System.out.println("\n--- REPORT WILDLIFE INCIDENT ---");

        String incidentId = readRequired("Enter incident ID (e.g. IN1234): ");

        if (!incidentId.matches("[A-Z]{2}\\d{4}")) {
            System.out.println("Invalid Incident ID. Use format IN1234.");
            return;
        }
        String animalType = selectAnimalType();

        System.out.println("\nExample species:");
        if (animalType.equals("Bird")) {
            System.out.println("Eagle, Parrot, Crow, Owl");
        } else if (animalType.equals("Reptile")) {
            System.out.println("Snake, Turtle, Lizard, Crocodile");
        } else {
            System.out.println("Elephant, Monkey, Deer, Dog");
        }

        String species = readRequired("Enter species: ");
        String condition = selectCondition();

        int numberOfAnimals;

        do {
            numberOfAnimals = readNumber("Enter number of animals: ");

            if (numberOfAnimals <= 0) {
                System.out.println("Enter a number greater than zero.");
            }
        } while (numberOfAnimals <= 0);

        String location = readRequired("Enter approximate location: ");
        boolean immediateDanger = selectDanger();
        String specialRequirements = selectRequirement();

        String reporterContact =
                readRequired("Enter reporter contact (phone/email): ");

        Animal animal = new Animal(
                animalType, species, condition, numberOfAnimals
        );

        Incident incident = new Incident(
                incidentId, animal, location, immediateDanger,
                specialRequirements, reporterContact
        );

        PriorityAssessment assessment = new PriorityAssessment();

        int score = assessment.calculatePriority(incident);
        String priorityName = assessment.determinePriority(score);

        incident.setPriority(new PriorityLevel(
                priorityName,
                "Automatically assessed based on incident conditions."
        ));

        System.out.println("Incident Priority: " + priorityName);

        try {
            System.out.println(incidentService.reportIncident(incident));
        } catch (InvalidIncidentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registerTeam(TeamService teamService) {

        System.out.println("\n--- REGISTER RESCUE TEAM ---");

        String teamId = readRequired("Enter team ID (e.g. TM1234): ");

        if (!teamId.matches("[A-Z]{2}\\d{4}")) {
            System.out.println("Invalid Team ID. Use format TM1234.");
            return;
        }
        String members = readRequired("Enter team members: ");

        List<String> categories = selectAnimalCategories();

        List<String> skills = readList(
                "Select Team Skills:",
                new String[]{
                        "Animal handling",
                        "First aid",
                        "Climbing",
                        "Wildlife rescue"
                }
        );

        List<String> equipment = readList(
                "Select Available Equipment:",
                new String[]{
                        "Climbing equipment",
                        "Animal carrier",
                        "Protective gloves",
                        "First aid kit"
                }
        );

        String baseLocation = readRequired("Enter team base location: ");

        int capacity;

        do {
            capacity = readNumber("Enter maximum capacity: ");

            if (capacity <= 0) {
                System.out.println("Capacity must be greater than zero.");
            }
        } while (capacity <= 0);

        RescueTeam team = new RescueTeam(
                teamId, members, categories, skills,
                equipment, baseLocation, capacity
        );

        try {
            System.out.println(teamService.registerTeam(team));
        } catch (InvalidTeamException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewIncidents(IncidentService incidentService) {

        System.out.println("\n--- ALL REPORTED INCIDENTS ---");

        if (incidentService.getAllIncidents().isEmpty()) {
            System.out.println("No incidents found.");
            return;
        }

        for (Incident incident : incidentService.getAllIncidents()) {
            System.out.println("------------------------------");
            System.out.println(incident.getIncidentDetails());
        }
    }

    private static void viewTeams(TeamService teamService) {

        System.out.println("\n--- AVAILABLE RESCUE TEAMS ---");

        if (teamService.getAvailableTeams().isEmpty()) {
            System.out.println("No available rescue teams found.");
            return;
        }

        for (RescueTeam team : teamService.getAvailableTeams()) {
            System.out.println("------------------------------");
            System.out.println("Team ID: " + team.getTeamId());
            System.out.println("Members: " + team.getMembers());
            System.out.println("Animal Categories: " + team.getAnimalCategories());
            System.out.println("Skills: " + team.getSkills());
            System.out.println("Equipment: " + team.getEquipment());
            System.out.println("Base Location: " + team.getBaseLocation());
            System.out.println("Capacity: " + team.getCurrentWorkload()
                    + "/" + team.getMaxCapacity());
        }
    }

    private static void assignTeam(
            IncidentService incidentService,
            TeamService teamService) {

        System.out.println("\n--- ASSIGN RESCUE TEAM ---");

        String incidentId = readRequired("Enter incident ID: ");
        String teamId = readRequired("Enter rescue team ID: ");

        Incident incident = incidentService.getIncident(incidentId);
        RescueTeam team = teamService.getTeam(teamId);

        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }

        if (team == null) {
            System.out.println("Rescue team not found.");
            return;
        }

        Coordinator coordinator = new Coordinator(
                "System Coordinator",
                "0000000000",
                "coordinator@rescue.com",
                "COORD001"
        );

        try {
            coordinator.assignTeam(incident, team);
            incidentService.updateIncident(incident);
            teamService.updateTeam(team);

            System.out.println("Team assignment completed.");

        } catch (AssignmentException e) {
            System.out.println("Assignment failed: " + e.getMessage());
        }
    }

    private static void updateIncidentStatus(
            IncidentService incidentService) {

        System.out.println("\n--- UPDATE INCIDENT STATUS ---");

        String incidentId = readRequired("Enter incident ID: ");

        Incident incident = incidentService.getIncident(incidentId);

        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }

        System.out.println("Current Status: " + incident.getStatus());

        System.out.println("1. Pending");
        System.out.println("2. Assigned");
        System.out.println("3. In Progress");
        System.out.println("4. Completed");
        System.out.println("5. Cancelled");

        int choice = readNumber("Select new status: ");

        String status;

        switch (choice) {
            case 1: status = "Pending"; break;
            case 2: status = "Assigned"; break;
            case 3: status = "In Progress"; break;
            case 4: status = "Completed"; break;
            case 5: status = "Cancelled"; break;
            default:
                System.out.println("Invalid status choice.");
                return;
        }

        incident.updateStatus(status);
        incidentService.updateIncident(incident);

        System.out.println("Incident status updated successfully.");
    }
}
