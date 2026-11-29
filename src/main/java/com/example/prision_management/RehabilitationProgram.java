package com.example.prision_management;

public class RehabilitationProgram {

    private String programName;
    private String description;
    private int duration;

    public RehabilitationProgram(String programName, String description, int duration) {
        this.programName = programName;
        this.description = description;
        this.duration = duration;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public boolean createProgram() {
        if (programName == null || programName.isBlank()) {
            return false;
        }
        if (description == null || description.isBlank()) {
            return false;
        }
        if (duration <= 0) {
            return false;
        }
        return true;
    }

    public String getDetails() {
        return programName + " | " + duration + " days | " + description;
    }

    @Override
    public String toString() {
        return "RehabilitationProgram{" +
                "programName='" + programName + '\'' +
                ", description='" + description + '\'' +
                ", duration=" + duration +
                '}';
    }
}