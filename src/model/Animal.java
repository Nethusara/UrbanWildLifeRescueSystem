package model;

public class Animal {

    private String animalType;
    private String species;
    private String condition;
    private int numberOfAnimals;

    public Animal(String animalType, String species, String condition, int numberOfAnimals) {
        this.animalType = animalType;
        this.species = species;
        this.condition = condition;
        this.numberOfAnimals = numberOfAnimals;
    }

    public String getAnimalType() {
        return animalType;
    }

    public String getSpecies() {
        return species;
    }

    public String getCondition() {
        return condition;
    }

    public int getNumberOfAnimals() {
        return numberOfAnimals;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getAnimalDetails() {
        return "Animal Type: " + animalType +
                "\nSpecies: " + species +
                "\nCondition: " + condition +
                "\nNumber of Animals: " + numberOfAnimals;
    }
}

