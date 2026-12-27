package com.nsu.ewr.logic;

import com.nsu.ewr.model.Treatments;

import java.util.ArrayList;
import java.util.TreeMap;

public class TaskMan {

    private ArrayList<Treatments> requiredTasksList;
    private ArrayList<Treatments> leftoutTasksList;

    // Constructor
    public TaskMan(ArrayList<Treatments> treatments) {

        this.requiredTasksList = treatments;
        this.leftoutTasksList = new ArrayList<>();
    }

    // Create the daily schedule
    public void makeSchedule() {

        TreeMap<Integer, TaskHour> hoursList = new TreeMap<>();

        leftoutTasksList.clear();

        for (Treatments treatment : requiredTasksList) {

            try {

                int hour = Integer.parseInt(treatment.getStartTime());

                if (hour < 0 || hour > 23) {
                    leftoutTasksList.add(treatment);
                    continue;
                }

                if (!hoursList.containsKey(hour)) {

                    TaskHour taskHour = new TaskHour(hour);
                    hoursList.put(hour, taskHour);
                }

                TaskHour taskHour = hoursList.get(hour);

                boolean allocated = taskHour.addTaskToHour(treatment);

                if (!allocated) {
                    leftoutTasksList.add(treatment);
                }

            } catch (NumberFormatException e) {

                leftoutTasksList.add(treatment);
            }
        }

        // Display all scheduled hours
        for (TaskHour taskHour : hoursList.values()) {

            if (!taskHour.isTasksEmpty()) {
                taskHour.printHourSchedule();
            }
        }

        // Display treatments that could not be scheduled
        if (!leftoutTasksList.isEmpty()) {

            System.out.println("\n========== UNSCHEDULED TREATMENTS ==========");

            for (Treatments treatment : leftoutTasksList) {
                System.out.println(treatment);
            }
        }
    }

    // Get treatments that could not be scheduled
    public ArrayList<Treatments> getLeftoutTasksList() {
        return leftoutTasksList;
    }
}