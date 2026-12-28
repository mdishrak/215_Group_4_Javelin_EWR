package com.nsu.ewr.logic;

import com.nsu.ewr.model.Treatments;
import com.nsu.ewr.model.Animals;
import com.nsu.ewr.model.Tasks;
import java.util.ArrayList;

public class TaskHour {

    private int hour;
    private ArrayList<Treatments> tasks;

    
    public TaskHour(int hour) {
        this.hour = hour;
        this.tasks = new ArrayList<>();
    }

    
    public boolean addTaskToHour(Treatments treatment) {

        if (tasks.size() >= 5) {
            return false;
        }

        tasks.add(treatment);
        return true;
    }

   
    public boolean isTasksEmpty() {
        return tasks.isEmpty();
    }

   
    public void printHourSchedule() {

        System.out.println("\n========== " + hour + ":00 ==========");

        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled.");
            return;
        }

        for (Treatments treatment : tasks) {
            System.out.println(treatment);
        }
    }


    public int getHour() {
        return hour;
    }

    public ArrayList<Treatments> getTasks() {
        return tasks;
    }
}