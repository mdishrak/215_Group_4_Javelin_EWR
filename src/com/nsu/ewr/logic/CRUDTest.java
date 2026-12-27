package com.nsu.ewr.logic;

import com.nsu.ewr.model.Animals;

public class CRUDTest {

    public static void main(String[] args) {

        EWRManager manager = new EWRManager();

        try {

            // CREATE
            System.out.println("\n--- CREATE ---");

            Animals animal = new Animals(
                    "A001",
                    "Leo",
                    "Lion"
            );

            manager.addAnimal(animal);

            System.out.println("Animal added successfully.");

            // READ
            System.out.println("\n--- READ ---");

            for (Animals a : manager.getAnimals()) {
                System.out.println(a);
            }

            // UPDATE
            System.out.println("\n--- UPDATE ---");

            Animals updatedAnimal = new Animals(
                    "A001",
                    "Leo Updated",
                    "African Lion"
            );

            manager.updateAnimal(updatedAnimal);

            System.out.println("Animal updated successfully.");

            System.out.println(manager.findAnimal("A001"));

            // DELETE
            System.out.println("\n--- DELETE ---");

            manager.deleteAnimal("A001");

            System.out.println("Animal deleted successfully.");

            System.out.println("Remaining animals: "
                    + manager.getAnimals().size());

        } catch (EWRException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}