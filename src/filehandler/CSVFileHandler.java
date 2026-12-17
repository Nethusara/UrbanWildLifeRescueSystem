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
                            incident.getStatus() + "\n"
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

                if (data.length != 9) {
                    continue;
                }

                Animal animal = new Animal(
                        data[1], data[2], data[3],
                        Integer.parseInt(data[6])
                );

                Incident incident = new Incident(
                        data[0], animal, data[4],
                        Boolean.parseBoolean(data[5]),
                        "", data[7]
                );

                incident.updateStatus(data[8]);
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
}
