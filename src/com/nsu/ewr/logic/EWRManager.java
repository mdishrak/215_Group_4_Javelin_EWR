package com.nsu.ewr.logic;

import com.nsu.ewr.model.Animals;
import com.nsu.ewr.model.Tasks;
import com.nsu.ewr.model.Treatments;
import java.util.ArrayList;

public class EWRManager implements EWROperations {

    private FileManager fileManager;
    private ArrayList<Animals> animalsList;
    private ArrayList<Tasks> tasksList;
    private ArrayList<Treatments> treatmentsList;

    public EWRManager() {
        fileManager = new FileManager();
        fileManager.initializeFiles();

        animalsList = fileManager.readAnimals();
        tasksList = fileManager.readTasks();
        treatmentsList = fileManager.readTreatments();
    }

    @Override
    public void addAnimal(Animals animal) throws EWRException {
        if (animal.getAnimalID().isEmpty()
                || animal.getAnimalName().isEmpty()
                || animal.getAnimalSpecies().isEmpty()) {
            throw new EWRException("All animal fields are required.");
        }

        if (findAnimal(animal.getAnimalID()) != null) {
            throw new EWRException("Animal ID already exists.");
        }

        animalsList.add(animal);
        fileManager.saveAnimals(animalsList);
    }

    @Override
    public ArrayList<Animals> getAnimals() {
        return animalsList;
    }

    @Override
    public Animals findAnimal(String animalID) {
        for (Animals animal : animalsList) {
            if (animal.getAnimalID().equals(animalID)) {
                return animal;
            }
        }
        return null;
    }

    @Override
    public void updateAnimal(Animals animal) throws EWRException {
        Animals existing = findAnimal(animal.getAnimalID());

        if (existing == null) {
            throw new EWRException("Animal not found.");
        }

        if (animal.getAnimalName().isEmpty()
                || animal.getAnimalSpecies().isEmpty()) {
            throw new EWRException("Name and species are required.");
        }

        existing.setAnimalName(animal.getAnimalName());
        existing.setAnimalSpecies(animal.getAnimalSpecies());

        fileManager.saveAnimals(animalsList);
    }

    @Override
    public void deleteAnimal(String animalID) throws EWRException {
        Animals animal = findAnimal(animalID);

        if (animal == null) {
            throw new EWRException("Animal not found.");
        }

        for (Treatments treatment : treatmentsList) {
            if (treatment.getAniID().equals(animalID)) {
                throw new EWRException("Animal has existing treatments.");
            }
        }

        animalsList.remove(animal);
        fileManager.saveAnimals(animalsList);
    }

    @Override
    public void addTask(Tasks task) throws EWRException {
        if (task.getTaskID().isEmpty()
                || task.getTaskDesc().isEmpty()
                || task.getTaskTime().isEmpty()) {
            throw new EWRException("All task fields are required.");
        }

        if (task.getTaskDur() <= 0) {
            throw new EWRException("Duration must be greater than zero.");
        }

        if (findTask(task.getTaskID()) != null) {
            throw new EWRException("Task ID already exists.");
        }

        tasksList.add(task);
        fileManager.saveTasks(tasksList);
    }

    @Override
    public ArrayList<Tasks> getTasks() {
        return tasksList;
    }

    @Override
    public Tasks findTask(String taskID) {
        for (Tasks task : tasksList) {
            if (task.getTaskID().equals(taskID)) {
                return task;
            }
        }
        return null;
    }

    @Override
    public void updateTask(Tasks task) throws EWRException {
        Tasks existing = findTask(task.getTaskID());

        if (existing == null) {
            throw new EWRException("Task not found.");
        }

        if (task.getTaskDesc().isEmpty()
                || task.getTaskTime().isEmpty()
                || task.getTaskDur() <= 0) {
            throw new EWRException("Invalid task information.");
        }

        existing.setTaskDesc(task.getTaskDesc());
        existing.setTaskDur(task.getTaskDur());
        existing.setTaskTime(task.getTaskTime());

        fileManager.saveTasks(tasksList);
    }

    @Override
    public void deleteTask(String taskID) throws EWRException {
        Tasks task = findTask(taskID);

        if (task == null) {
            throw new EWRException("Task not found.");
        }

        for (Treatments treatment : treatmentsList) {
            if (treatment.getTaskID().equals(taskID)) {
                throw new EWRException("Task has existing treatments.");
            }
        }

        tasksList.remove(task);
        fileManager.saveTasks(tasksList);
    }

    @Override
    public void addTreatment(Treatments treatment) throws EWRException {
        if (treatment.getTreatID().isEmpty()
                || treatment.getAniID().isEmpty()
                || treatment.getTaskID().isEmpty()
                || treatment.getStartTime().isEmpty()) {
            throw new EWRException("All treatment fields are required.");
        }

        if (findTreatment(treatment.getTreatID()) != null) {
            throw new EWRException("Treatment ID already exists.");
        }

        if (findAnimal(treatment.getAniID()) == null) {
            throw new EWRException("Animal does not exist.");
        }

        if (findTask(treatment.getTaskID()) == null) {
            throw new EWRException("Task does not exist.");
        }

        int hour = Integer.parseInt(treatment.getStartTime());

        if (hour < 0 || hour > 23) {
            throw new EWRException("Start hour must be between 0 and 23.");
        }

        treatmentsList.add(treatment);
        fileManager.saveTreatments(treatmentsList);
    }

    @Override
    public ArrayList<Treatments> getTreatments() {
        return treatmentsList;
    }

    @Override
    public Treatments findTreatment(String treatmentID) {
        for (Treatments treatment : treatmentsList) {
            if (treatment.getTreatID().equals(treatmentID)) {
                return treatment;
            }
        }
        return null;
    }

    @Override
    public void updateTreatment(Treatments treatment) throws EWRException {
        Treatments existing = findTreatment(treatment.getTreatID());

        if (existing == null) {
            throw new EWRException("Treatment not found.");
        }

        if (findAnimal(treatment.getAniID()) == null) {
            throw new EWRException("Animal does not exist.");
        }

        if (findTask(treatment.getTaskID()) == null) {
            throw new EWRException("Task does not exist.");
        }

        int hour = Integer.parseInt(treatment.getStartTime());

        if (hour < 0 || hour > 23) {
            throw new EWRException("Start hour must be between 0 and 23.");
        }

        existing.setAniID(treatment.getAniID());
        existing.setTaskID(treatment.getTaskID());
        existing.setStartTime(treatment.getStartTime());

        fileManager.saveTreatments(treatmentsList);
    }

    @Override
    public void deleteTreatment(String treatmentID) throws EWRException {
        Treatments treatment = findTreatment(treatmentID);

        if (treatment == null) {
            throw new EWRException("Treatment not found.");
        }

        treatmentsList.remove(treatment);
        fileManager.saveTreatments(treatmentsList);
    }

    @Override
    public void generateSchedule() {
        TaskMan scheduler = new TaskMan(treatmentsList);
        scheduler.makeSchedule();
    }
}
