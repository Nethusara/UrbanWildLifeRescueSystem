package model;

import java.util.List;

public class RescueTeam {

    private String teamId;
    private String members;
    private List<String> animalCategories;
    private List<String> skills;
    private List<String> equipment;
    private String baseLocation;
    private boolean availability;
    private int maxCapacity;
    private int currentWorkload;

    public RescueTeam(String teamId, String members, List<String> animalCategories, List<String> skills, List<String> equipment, String baseLocation, int maxCapacity) {
        this.teamId = teamId;
        this.members = members;
        this.animalCategories = animalCategories;
        this.skills = skills;
        this.equipment = equipment;
        this.baseLocation = baseLocation;
        this.maxCapacity = maxCapacity;
        this.currentWorkload = 0;
        this.availability = true;
    }

    public String getTeamId() {
        return teamId;
    }

    public boolean isAvailable() {
        return availability && currentWorkload < maxCapacity;
    }

    public boolean canHandle(Incident incident) {
        return animalCategories.contains(
                incident.getAnimal().getAnimalType());
    }

    public void updateWorkload(int amount) {
        currentWorkload += amount;

        if (currentWorkload >= maxCapacity) {
            availability = false;
        } else {
            availability = true;
        }
    }

    public String getMembers() {
        return members;
    }

    public List<String> getAnimalCategories() {
        return animalCategories;
    }

    public List<String> getSkills() {
        return skills;
    }

    public List<String> getEquipment() {
        return equipment;
    }

    public String getBaseLocation() {
        return baseLocation;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getCurrentWorkload() {
        return currentWorkload;
    }
}
