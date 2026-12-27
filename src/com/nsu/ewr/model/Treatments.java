package com.nsu.ewr.model;

public class Treatments {

    private String treatID;
    private String aniID;
    private String taskID;
    private String startTime;

    // Constructor
    public Treatments(String treatID, String aniID, String taskID, String startTime) {
        this.treatID = treatID;
        this.aniID = aniID;
        this.taskID = taskID;
        this.startTime = startTime;
    }

    // Getters
    public String getTreatID() {
        return treatID;
    }

    public String getAniID() {
        return aniID;
    }

    public String getTaskID() {
        return taskID;
    }

    public String getStartTime() {
        return startTime;
    }

    // Setters
    public void setTreatID(String treatID) {
        this.treatID = treatID;
    }

    public void setAniID(String aniID) {
        this.aniID = aniID;
    }

    public void setTaskID(String taskID) {
        this.taskID = taskID;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    // Display treatment information
    @Override
    public String toString() {
        return "Treatment ID: " + treatID
                + ", Animal ID: " + aniID
                + ", Task ID: " + taskID
                + ", Start Time: " + startTime;
    }
}