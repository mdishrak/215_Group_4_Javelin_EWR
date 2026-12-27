package com.nsu.ewr.logic;

import com.nsu.ewr.model.Animals;
import com.nsu.ewr.model.Tasks;
import com.nsu.ewr.model.Treatments;

import java.util.ArrayList;

public class EWRManager {

    private FileManager fileManager;

    private ArrayList<Animals> animalsList;
    private ArrayList<Tasks> tasksList;
    private ArrayList<Treatments> treatmentsList;

    // Constructor
    public EWRManager() {

        fileManager = new FileManager();

        // Create files if they do not exist
        fileManager.initializeFiles();

        // Load existing records
        animalsList = fileManager.readAnimals();
        tasksList = fileManager.readTasks();
        treatmentsList = fileManager.readTreatments();
    }

    // ==========================================
    // ANIMAL MANAGEMENT
    // ==========================================

    // Add an animal
    public void addAnimal(Animals animal) throws EWRException {

        if (animal.getAnimalID().trim().isEmpty()
                || animal.getAnimalName().trim().isEmpty()
                || animal.getAnimalSpecies().trim().isEmpty()) {

            throw new EWRException("Animal information cannot be empty.");
        }

        if (findAnimal(animal.getAnimalID()) != null) {
            throw new EWRException("An animal with this ID already exists.");
        }

        animalsList.add(animal);

        fileManager.saveAnimals(animalsList);
    }

    // View all animals
    public ArrayList<Animals> getAnimals() {

        return animalsList;
    }

    // Search for an animal using its ID
    public Animals findAnimal(String animalID) {

        for (Animals animal : animalsList) {

            if (animal.getAnimalID().equalsIgnoreCase(animalID)) {
                return animal;
            }
        }

        return null;
    }

    // Update an animal
    public void updateAnimal(Animals updatedAnimal) throws EWRException {

        Animals existingAnimal = findAnimal(updatedAnimal.getAnimalID());

        if (existingAnimal == null) {
            throw new EWRException("Animal not found.");
        }

        if (updatedAnimal.getAnimalName().trim().isEmpty()
                || updatedAnimal.getAnimalSpecies().trim().isEmpty()) {

            throw new EWRException("Animal name and species cannot be empty.");
        }

        existingAnimal.setAnimalName(updatedAnimal.getAnimalName());
        existingAnimal.setAnimalSpecies(updatedAnimal.getAnimalSpecies());

        fileManager.saveAnimals(animalsList);
    }

    // Delete an animal
    public void deleteAnimal(String animalID) throws EWRException {

        Animals animal = findAnimal(animalID);

        if (animal == null) {
            throw new EWRException("Animal not found.");
        }

        // Check whether the animal has an assigned treatment
        for (Treatments treatment : treatmentsList) {

            if (treatment.getAniID().equalsIgnoreCase(animalID)) {
                throw new EWRException(
                        "Cannot delete this animal because it has assigned treatments."
                );
            }
        }

        animalsList.remove(animal);

        fileManager.saveAnimals(animalsList);
    }

        // ==========================================
    // TASK MANAGEMENT
    // ==========================================

    // Add a task
    public void addTask(Tasks task) throws EWRException {

        if (task.getTaskID().trim().isEmpty()
                || task.getTaskDesc().trim().isEmpty()
                || task.getTaskTime().trim().isEmpty()) {

            throw new EWRException("Task information cannot be empty.");
        }

        if (task.getTaskDur() <= 0) {
            throw new EWRException("Task duration must be greater than zero.");
        }

        if (findTask(task.getTaskID()) != null) {
            throw new EWRException("A task with this ID already exists.");
        }

        tasksList.add(task);

        fileManager.saveTasks(tasksList);
    }

    // View all tasks
    public ArrayList<Tasks> getTasks() {
        return tasksList;
    }

    // Search for a task
    public Tasks findTask(String taskID) {

        for (Tasks task : tasksList) {

            if (task.getTaskID().equalsIgnoreCase(taskID)) {
                return task;
            }
        }

        return null;
    }

    // Update a task
    public void updateTask(Tasks updatedTask) throws EWRException {

        Tasks existingTask = findTask(updatedTask.getTaskID());

        if (existingTask == null) {
            throw new EWRException("Task not found.");
        }

        if (updatedTask.getTaskDesc().trim().isEmpty()
                || updatedTask.getTaskTime().trim().isEmpty()
                || updatedTask.getTaskDur() <= 0) {

            throw new EWRException("Invalid task information.");
        }

        existingTask.setTaskDesc(updatedTask.getTaskDesc());
        existingTask.setTaskDur(updatedTask.getTaskDur());
        existingTask.setTaskTime(updatedTask.getTaskTime());

        fileManager.saveTasks(tasksList);
    }

    // Delete a task
    public void deleteTask(String taskID) throws EWRException {

        Tasks task = findTask(taskID);

        if (task == null) {
            throw new EWRException("Task not found.");
        }

        // Check whether the task has assigned treatments
        for (Treatments treatment : treatmentsList) {

            if (treatment.getTaskID().equalsIgnoreCase(taskID)) {
                throw new EWRException(
                        "Cannot delete this task because it has assigned treatments."
                );
            }
        }

        tasksList.remove(task);

        fileManager.saveTasks(tasksList);
    }

    // ==========================================
    // TREATMENT MANAGEMENT
    // ==========================================

    // Add a treatment
    public void addTreatment(Treatments treatment) throws EWRException {

        if (treatment.getTreatID().trim().isEmpty()
                || treatment.getAniID().trim().isEmpty()
                || treatment.getTaskID().trim().isEmpty()
                || treatment.getStartTime().trim().isEmpty()) {

            throw new EWRException("Treatment information cannot be empty.");
        }

        if (findTreatment(treatment.getTreatID()) != null) {
            throw new EWRException("Treatment ID already exists.");
        }

        if (findAnimal(treatment.getAniID()) == null) {
            throw new EWRException("Animal ID does not exist.");
        }

        if (findTask(treatment.getTaskID()) == null) {
            throw new EWRException("Task ID does not exist.");
        }

        int hour;

        try {
            hour = Integer.parseInt(treatment.getStartTime());
        } catch (NumberFormatException e) {
            throw new EWRException("Start time must be a valid hour.");
        }

        if (hour < 0 || hour > 23) {
            throw new EWRException("Start time must be between 0 and 23.");
        }

        treatmentsList.add(treatment);

        fileManager.saveTreatments(treatmentsList);
    }

    // View all treatments
    public ArrayList<Treatments> getTreatments() {
        return treatmentsList;
    }

    // Search for a treatment
    public Treatments findTreatment(String treatmentID) {

        for (Treatments treatment : treatmentsList) {

            if (treatment.getTreatID().equalsIgnoreCase(treatmentID)) {
                return treatment;
            }
        }

        return null;
    }

    // Update a treatment
    public void updateTreatment(Treatments updatedTreatment)
            throws EWRException {

        Treatments existingTreatment =
                findTreatment(updatedTreatment.getTreatID());

        if (existingTreatment == null) {
            throw new EWRException("Treatment not found.");
        }

        if (findAnimal(updatedTreatment.getAniID()) == null) {
            throw new EWRException("Animal ID does not exist.");
        }

        if (findTask(updatedTreatment.getTaskID()) == null) {
            throw new EWRException("Task ID does not exist.");
        }

        int hour;

        try {
            hour = Integer.parseInt(updatedTreatment.getStartTime());
        } catch (NumberFormatException e) {
            throw new EWRException("Start time must be a valid hour.");
        }

        if (hour < 0 || hour > 23) {
            throw new EWRException("Start time must be between 0 and 23.");
        }

        existingTreatment.setAniID(updatedTreatment.getAniID());
        existingTreatment.setTaskID(updatedTreatment.getTaskID());
        existingTreatment.setStartTime(updatedTreatment.getStartTime());

        fileManager.saveTreatments(treatmentsList);
    }

    // Delete a treatment
    public void deleteTreatment(String treatmentID) throws EWRException {

        Treatments treatment = findTreatment(treatmentID);

        if (treatment == null) {
            throw new EWRException("Treatment not found.");
        }

        treatmentsList.remove(treatment);

        fileManager.saveTreatments(treatmentsList);
    }

    // ==========================================
    // SCHEDULING
    // ==========================================

    // Generate the daily schedule
    public void generateSchedule() {

        TaskMan scheduler = new TaskMan(treatmentsList);

        scheduler.makeSchedule();
    }
}