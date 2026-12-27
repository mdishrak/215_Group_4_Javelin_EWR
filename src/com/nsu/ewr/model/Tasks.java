package com.nsu.ewr.model;

public class Tasks {

    private String taskID;
    private String taskDesc;
    private int taskDur;
    private String taskTime;

    // Constructor
    public Tasks(String taskID, String taskDesc, int taskDur, String taskTime) {
        this.taskID = taskID;
        this.taskDesc = taskDesc;
        this.taskDur = taskDur;
        this.taskTime = taskTime;
    }

    // Getters
    public String getTaskID() {
        return taskID;
    }

    public String getTaskDesc() {
        return taskDesc;
    }

    public int getTaskDur() {
        return taskDur;
    }

    public String getTaskTime() {
        return taskTime;
    }

    // Setters
    public void setTaskID(String taskID) {
        this.taskID = taskID;
    }

    public void setTaskDesc(String taskDesc) {
        this.taskDesc = taskDesc;
    }

    public void setTaskDur(int taskDur) {
        this.taskDur = taskDur;
    }

    public void setTaskTime(String taskTime) {
        this.taskTime = taskTime;
    }

    // Display task information
    @Override
    public String toString() {
        return taskID + " - " + taskDesc + ", "
                + taskDur + " minutes at " + taskTime;
    }
}