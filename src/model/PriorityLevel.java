package model;

public class PriorityLevel {

    private String levelName;
    private String description;

    public PriorityLevel(String levelName, String description) {
        this.levelName = levelName;
        this.description = description;
    }

    public String getLevelName() {
        return levelName;
    }

    public String getDescription() {
        return description;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return levelName;
    }
}
