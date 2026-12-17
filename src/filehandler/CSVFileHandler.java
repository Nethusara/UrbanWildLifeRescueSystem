package filehandler;

import model.Animal;
import model.Incident;
import model.RescueTeam;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import model.RescueReport;

public class CSVFileHandler {

    private String incidentFilePath = "incidents.csv";
    private String teamFilePath = "teams.csv";

    public boolean saveIncident(Incident incident) {

        try (FileWriter writer = new FileWriter(incidentFilePath, true)) {


            writer.write(
                    incident.getIncidentId() + "," +
                            incident.getAnimal().getAnimalType() + "," +
                            incident.getAnimal().getSpecies() + "," +
                            incident.getAnimal().getCondition() + "," +
                            incident.getLocation() + "," +
                            incident.isImmediateDanger() + "," +
                            incident.getAnimal().getNumberOfAnimals() + "," +
                            incident.getReporterContact() + "," +
                            incident.getStatus() + "," +
                            incident.getSpecialRequirements().replace(",", ";") + "," +
                            (incident.getPriority() == null ? "" : incident.getPriority().getLevelName()) + "," +
                            (incident.getPriority() == null ? "" : incident.getPriority().getDescription()) + "\n"
            );


            return true;

        } catch (IOException e) {
            System.out.println("Error saving incident: " + e.getMessage());
            return false;
        }
    }


    public List<Incident> loadIncidents() {

        List<Incident> incidents = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(incidentFilePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 9 && data.length != 12) {
                    continue;
                }

                Animal animal = new Animal(
                        data[1],
                        data[2],
                        data[3],
                        Integer.parseInt(data[6])
                );

                String specialRequirements = "";

                if (data.length == 12) {
                    specialRequirements = data[9].replace(";", ", ");
                }

                Incident incident = new Incident(
                        data[0],
                        animal,
                        data[4],
                        Boolean.parseBoolean(data[5]),
                        specialRequirements,
                        data[7]
                );

                incident.updateStatus(data[8]);

                if (data.length == 12 && !data[10].isEmpty()) {

                    model.PriorityLevel priority = new model.PriorityLevel(
                            data[10],
                            data[11]
                    );

                    incident.setPriority(priority);
                }

                incidents.add(incident);
            }

        } catch (IOException e) {
            System.out.println("Error loading incidents: " + e.getMessage());
        }

        return incidents;
    }


    public boolean saveTeam(RescueTeam team) {

        try (FileWriter writer = new FileWriter(teamFilePath, true)) {

            writer.write(
                    team.getTeamId() + "," +
                            team.getMembers() + "," +
                            String.join("|", team.getAnimalCategories()) + "," +
                            String.join("|", team.getSkills()) + "," +
                            String.join("|", team.getEquipment()) + "," +
                            team.getBaseLocation() + "," +
                            team.getMaxCapacity() + "," +
                            team.getCurrentWorkload() + "\n"
            );

            return true;

        } catch (IOException e) {
            System.out.println("Error saving team: " + e.getMessage());
            return false;
        }
    }

    public List<RescueTeam> loadTeams() {

        List<RescueTeam> teams = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(teamFilePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 8) {
                    continue;
                }

                RescueTeam team = new RescueTeam(
                        data[0],
                        data[1],
                        Arrays.asList(data[2].split("\\|")),
                        Arrays.asList(data[3].split("\\|")),
                        Arrays.asList(data[4].split("\\|")),
                        data[5],
                        Integer.parseInt(data[6])
                );

                team.updateWorkload(Integer.parseInt(data[7]));

                teams.add(team);
            }

        } catch (IOException e) {
            System.out.println("Error loading teams: " + e.getMessage());
        }

        return teams;
    }

    public boolean saveReport(RescueReport report) {

        try (FileWriter writer = new FileWriter("rescue_reports.csv", true)) {

            writer.write(
                    report.getReportId() + "," +
                            report.getGeneratedDate() + "," +
                            report.getCompletedCount() + "," +
                            report.getPendingCount() + "," +
                            report.getReportContent().replace(",", ";") + "\n"
            );

            return true;

        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
            return false;
        }
    }



    public boolean updateIncidents(List<Incident> incidents) {

        try (FileWriter writer = new FileWriter(incidentFilePath, false)) {

            for (Incident incident : incidents) {

                writer.write(
                        incident.getIncidentId() + "," +
                                incident.getAnimal().getAnimalType() + "," +
                                incident.getAnimal().getSpecies() + "," +
                                incident.getAnimal().getCondition() + "," +
                                incident.getLocation() + "," +
                                incident.isImmediateDanger() + "," +
                                incident.getAnimal().getNumberOfAnimals() + "," +
                                incident.getReporterContact() + "," +
                                incident.getStatus() + "," +
                                incident.getSpecialRequirements().replace(",", ";") + "," +
                                (incident.getPriority() == null ? "" :
                                        incident.getPriority().getLevelName()) + "," +
                                (incident.getPriority() == null ? "" :
                                        incident.getPriority().getDescription()) +
                                "\n"
                );
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error updating incidents: " + e.getMessage());
            return false;
        }
    }


    public boolean updateTeams(List<RescueTeam> teams) {

        try (FileWriter writer = new FileWriter(teamFilePath, false)) {

            for (RescueTeam team : teams) {

                writer.write(
                        team.getTeamId() + "," +
                                team.getMembers() + "," +
                                String.join("|", team.getAnimalCategories()) + "," +
                                String.join("|", team.getSkills()) + "," +
                                String.join("|", team.getEquipment()) + "," +
                                team.getBaseLocation() + "," +
                                team.getMaxCapacity() + "," +
                                team.getCurrentWorkload() + "\n"
                );
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error updating teams: " + e.getMessage());
            return false;
        }
    }



}
