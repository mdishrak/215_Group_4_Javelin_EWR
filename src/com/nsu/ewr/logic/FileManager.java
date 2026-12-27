package com.nsu.ewr.logic;

import com.nsu.ewr.model.Animals;
import com.nsu.ewr.model.Tasks;
import com.nsu.ewr.model.Treatments;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.ArrayList;

///  Ishrak : the entry point basically gets the pathwork done arki in the data files, and fetches and stores them in variables (final) 

public class FileManager {

    private static final String DATA_FOLDER = "data/";

    private static final String ANIMALS_FILE = DATA_FOLDER + "animals.txt";
    private static final String TASKS_FILE = DATA_FOLDER + "tasks.txt";
    private static final String TREATMENTS_FILE = DATA_FOLDER + "treatments.txt";

    // Create the data folder and text files if they do not exist
    public void initializeFiles() {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdir();
        }

        try {
            new File(ANIMALS_FILE).createNewFile();
            new File(TASKS_FILE).createNewFile();
            new File(TREATMENTS_FILE).createNewFile();

        } catch (IOException e) {
            System.out.println("Error initializing files: " + e.getMessage());
        }
    }

    // Read animals from animals.txt
    public ArrayList<Animals> readAnimals() {

        ArrayList<Animals> animalsList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ANIMALS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 3) {
                    Animals animal = new Animals(
                            data[0],
                            data[1],
                            data[2]
                    );

                    animalsList.add(animal);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading animals: " + e.getMessage());
        }

        return animalsList;
    }

    // Save animals to animals.txt
    public void saveAnimals(ArrayList<Animals> animalsList) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ANIMALS_FILE))) {

            for (Animals animal : animalsList) {

                writer.write(
                        animal.getAnimalID() + "|"
                        + animal.getAnimalName() + "|"
                        + animal.getAnimalSpecies()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving animals: " + e.getMessage());
        }
    }

    // Read tasks from tasks.txt
    public ArrayList<Tasks> readTasks() {

        ArrayList<Tasks> tasksList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    try {
                        Tasks task = new Tasks(
                                data[0],
                                data[1],
                                Integer.parseInt(data[2]),
                                data[3]
                        );

                        tasksList.add(task);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid task duration: " + line);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading tasks: " + e.getMessage());
        }

        return tasksList;
    }

    // Save tasks to tasks.txt
    public void saveTasks(ArrayList<Tasks> tasksList) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TASKS_FILE))) {

            for (Tasks task : tasksList) {

                writer.write(
                        task.getTaskID() + "|"
                        + task.getTaskDesc() + "|"
                        + task.getTaskDur() + "|"
                        + task.getTaskTime()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Read treatments from treatments.txt
    public ArrayList<Treatments> readTreatments() {

        ArrayList<Treatments> treatmentsList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(TREATMENTS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    Treatments treatment = new Treatments(
                            data[0],
                            data[1],
                            data[2],
                            data[3]
                    );

                    treatmentsList.add(treatment);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading treatments: " + e.getMessage());
        }

        return treatmentsList;
    }

    // Save treatments to treatments.txt
    public void saveTreatments(ArrayList<Treatments> treatmentsList) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TREATMENTS_FILE))) {

            for (Treatments treatment : treatmentsList) {

                writer.write(
                        treatment.getTreatID() + "|"
                        + treatment.getAniID() + "|"
                        + treatment.getTaskID() + "|"
                        + treatment.getStartTime()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving treatments: " + e.getMessage());
        }
    }
}