/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nsu.ewr.model;


public class Animals {

    private String animalID;
    private String animalName;
    private String animalSpecies;

    // Constructor
    public Animals(String animalID, String animalName, String animalSpecies) {
        this.animalID = animalID;
        this.animalName = animalName;
        this.animalSpecies = animalSpecies;
    }

    // Getters
    public String getAnimalID() {
        return animalID;
    }

    public String getAnimalName() {
        return animalName;
    }

    public String getAnimalSpecies() {
        return animalSpecies;
    }

    // Setters
    public void setAnimalID(String animalID) {
        this.animalID = animalID;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public void setAnimalSpecies(String animalSpecies) {
        this.animalSpecies = animalSpecies;
    }

    // Display animal information
    @Override
    public String toString() {
        return animalID + " - " + animalName + " (" + animalSpecies + ")";
    }
}
