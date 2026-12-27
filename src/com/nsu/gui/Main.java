/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nsu.gui;

import com.nsu.ewr.logic.EWRManager;

public class Main {

    public static void main(String[] args) {

        System.out.println("------------------------------------");
        System.out.println("       GROUP 4 - JAVELIN EWR");
        System.out.println("------------------------------------");

        // Initialize the application manager
        EWRManager manager = new EWRManager();

        System.out.println("Emergency Wildlife Rescue Application");
        System.out.println("Project initialization successful.");

        // Display the number of existing records
        System.out.println("Animals loaded: "
                + manager.getAnimals().size());

        System.out.println("Tasks loaded: "
                + manager.getTasks().size());

        System.out.println("Treatments loaded: "
                + manager.getTreatments().size());

        System.out.println("------------------------------------");
    }
}
