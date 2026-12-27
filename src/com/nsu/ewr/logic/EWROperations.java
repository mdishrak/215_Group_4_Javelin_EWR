package com.nsu.ewr.logic;

import com.nsu.ewr.model.Animals;
import com.nsu.ewr.model.Tasks;
import com.nsu.ewr.model.Treatments;
import java.util.ArrayList;

public interface EWROperations {

    void addAnimal(Animals animal) throws EWRException;
    ArrayList<Animals> getAnimals();
    Animals findAnimal(String animalID);
    void updateAnimal(Animals animal) throws EWRException;
    void deleteAnimal(String animalID) throws EWRException;

    void addTask(Tasks task) throws EWRException;
    ArrayList<Tasks> getTasks();
    Tasks findTask(String taskID);
    void updateTask(Tasks task) throws EWRException;
    void deleteTask(String taskID) throws EWRException;

    void addTreatment(Treatments treatment) throws EWRException;
    ArrayList<Treatments> getTreatments();
    Treatments findTreatment(String treatmentID);
    void updateTreatment(Treatments treatment) throws EWRException;
    void deleteTreatment(String treatmentID) throws EWRException;

    void generateSchedule();
}
