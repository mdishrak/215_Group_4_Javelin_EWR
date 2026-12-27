package com.nsu.gui;

import com.nsu.ewr.logic.EWROperations;
import com.nsu.ewr.logic.EWRException;
import com.nsu.ewr.model.Animals;
import com.nsu.ewr.model.Tasks;
import com.nsu.ewr.model.Treatments;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainWindow extends JFrame {

    private EWROperations manager;

    private JTextArea animalArea;
    private JTextArea taskArea;
    private JTextArea treatmentArea;
    private JTextArea scheduleArea;

    private JLabel animalCount;
    private JLabel taskCount;
    private JLabel treatmentCount;

    private JTextField animalID;
    private JTextField animalName;
    private JTextField animalSpecies;

    private JTextField taskID;
    private JTextField taskDesc;
    private JTextField taskDuration;
    private JTextField taskTime;

    private JTextField treatmentID;
    private JTextField treatmentAnimalID;
    private JTextField treatmentTaskID;
    private JTextField treatmentStartTime;

    private final Color NAVY = new Color(32, 43, 60);
    private final Color BLUE = new Color(65, 105, 160);
    private final Color GREEN = new Color(55, 135, 95);
    private final Color ORANGE = new Color(205, 140, 55);
    private final Color RED = new Color(180, 65, 65);
    private final Color PURPLE = new Color(125, 85, 160);
    private final Color BACKGROUND = new Color(244, 246, 249);

    public MainWindow(EWROperations manager) {
        this.manager = manager;

        setTitle("Emergency Wildlife Rescue System");
        setSize(850, 580);
        setMinimumSize(new Dimension(750, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 14));
        tabs.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);

        tabs.addTab("Dashboard", createDashboard());
        tabs.addTab("Animals", createAnimalPanel());
        tabs.addTab("Tasks", createTaskPanel());
        tabs.addTab("Treatments", createTreatmentPanel());
        tabs.addTab("Schedule", createSchedulePanel());

        tabs.setBackgroundAt(0, new Color(220, 232, 245));
        tabs.setBackgroundAt(1, new Color(215, 238, 225));
        tabs.setBackgroundAt(2, new Color(220, 230, 247));
        tabs.setBackgroundAt(3, new Color(250, 235, 215));
        tabs.setBackgroundAt(4, new Color(235, 225, 245));

        for (int i = 0; i < tabs.getTabCount(); i++) {
            tabs.setForegroundAt(i, NAVY);
        }

        add(tabs);

        refreshAll();
    }

    private JPanel createDashboard() {
        JPanel panel = new JPanel(new BorderLayout(15, 25));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 5, 5));
        titlePanel.setBackground(NAVY);
        titlePanel.setBorder(new EmptyBorder(18, 10, 18, 10));

        JLabel title = new JLabel(
                "Wildlife Rescue Dashboard",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Emergency Wildlife Rescue Management System",
                SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(215, 225, 240));

        titlePanel.add(title);
        titlePanel.add(subtitle);

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(BACKGROUND);

        animalCount = new JLabel("0", SwingConstants.CENTER);
        taskCount = new JLabel("0", SwingConstants.CENTER);
        treatmentCount = new JLabel("0", SwingConstants.CENTER);

        cards.add(createDashboardCard("TOTAL ANIMALS", animalCount, BLUE));
        cards.add(createDashboardCard("TOTAL TASKS", taskCount, GREEN));
        cards.add(createDashboardCard("TOTAL TREATMENTS", treatmentCount, ORANGE));

        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(cards, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createDashboardCard(String title, JLabel count, Color color) {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(color);
        card.setBorder(new EmptyBorder(15, 10, 15, 10));

        JPanel content = new JPanel(new GridLayout(2, 1, 5, 5));
        content.setOpaque(false);

        JLabel heading = new JLabel(title, SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 15));
        heading.setForeground(Color.WHITE);

        count.setFont(new Font("Arial", Font.BOLD, 38));
        count.setForeground(Color.WHITE);
        count.setHorizontalAlignment(SwingConstants.CENTER);

        content.add(heading);
        content.add(count);

        card.add(content);

        return card;
    }

    private JPanel createAnimalPanel() {
        JPanel panel = createMainPanel();

        JPanel form = createFormPanel("Animal Information");

        animalID = new JTextField();
        animalName = new JTextField();
        animalSpecies = new JTextField();

        addField(form, "Animal ID:", animalID);
        addField(form, "Animal Name:", animalName);
        addField(form, "Animal Species:", animalSpecies);

        JButton addButton = createButton("Add Animal", GREEN);
        JButton updateButton = createButton("Update Animal", BLUE);
        JButton deleteButton = createButton("Delete Animal", RED);
        JButton clearButton = createButton("Clear Fields", NAVY);

        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        form.add(clearButton);

        animalArea = createTextArea();

        panel.add(form, BorderLayout.NORTH);
        panel.add(createListPanel("Animal Records", animalArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            try {
                Animals animal = new Animals(
                        animalID.getText().trim(),
                        animalName.getText().trim(),
                        animalSpecies.getText().trim()
                );

                manager.addAnimal(animal);
                refreshAll();
                clearAnimalFields();
                showMessage("Animal added successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        updateButton.addActionListener(e -> {
            try {
                Animals animal = new Animals(
                        animalID.getText().trim(),
                        animalName.getText().trim(),
                        animalSpecies.getText().trim()
                );

                manager.updateAnimal(animal);
                refreshAll();
                clearAnimalFields();
                showMessage("Animal updated successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            try {
                manager.deleteAnimal(animalID.getText().trim());
                refreshAll();
                clearAnimalFields();
                showMessage("Animal deleted successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        clearButton.addActionListener(e -> clearAnimalFields());

        return panel;
    }

    private JPanel createTaskPanel() {
        JPanel panel = createMainPanel();

        JPanel form = createFormPanel("Task Information");

        taskID = new JTextField();
        taskDesc = new JTextField();
        taskDuration = new JTextField();
        taskTime = new JTextField();

        addField(form, "Task ID:", taskID);
        addField(form, "Task Description:", taskDesc);
        addField(form, "Duration (minutes):", taskDuration);
        addField(form, "Task Time:", taskTime);

        JButton addButton = createButton("Add Task", GREEN);
        JButton updateButton = createButton("Update Task", BLUE);
        JButton deleteButton = createButton("Delete Task", RED);
        JButton clearButton = createButton("Clear Fields", NAVY);

        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        form.add(clearButton);

        taskArea = createTextArea();

        panel.add(form, BorderLayout.NORTH);
        panel.add(createListPanel("Task Records", taskArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            try {
                Tasks task = new Tasks(
                        taskID.getText().trim(),
                        taskDesc.getText().trim(),
                        Integer.parseInt(taskDuration.getText().trim()),
                        taskTime.getText().trim()
                );

                manager.addTask(task);
                refreshAll();
                clearTaskFields();
                showMessage("Task added successfully.");

            } catch (NumberFormatException ex) {
                showError("Duration must be a number.");
            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        updateButton.addActionListener(e -> {
            try {
                Tasks task = new Tasks(
                        taskID.getText().trim(),
                        taskDesc.getText().trim(),
                        Integer.parseInt(taskDuration.getText().trim()),
                        taskTime.getText().trim()
                );

                manager.updateTask(task);
                refreshAll();
                clearTaskFields();
                showMessage("Task updated successfully.");

            } catch (NumberFormatException ex) {
                showError("Duration must be a number.");
            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            try {
                manager.deleteTask(taskID.getText().trim());
                refreshAll();
                clearTaskFields();
                showMessage("Task deleted successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        clearButton.addActionListener(e -> clearTaskFields());

        return panel;
    }

    private JPanel createTreatmentPanel() {
        JPanel panel = createMainPanel();

        JPanel form = createFormPanel("Treatment Information");

        treatmentID = new JTextField();
        treatmentAnimalID = new JTextField();
        treatmentTaskID = new JTextField();
        treatmentStartTime = new JTextField();

        addField(form, "Treatment ID:", treatmentID);
        addField(form, "Animal ID:", treatmentAnimalID);
        addField(form, "Task ID:", treatmentTaskID);
        addField(form, "Start Hour (0-23):", treatmentStartTime);

        JButton addButton = createButton("Add Treatment", GREEN);
        JButton updateButton = createButton("Update Treatment", BLUE);
        JButton deleteButton = createButton("Delete Treatment", RED);
        JButton clearButton = createButton("Clear Fields", NAVY);

        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        form.add(clearButton);

        treatmentArea = createTextArea();

        panel.add(form, BorderLayout.NORTH);
        panel.add(createListPanel("Treatment Records", treatmentArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            try {
                Treatments treatment = new Treatments(
                        treatmentID.getText().trim(),
                        treatmentAnimalID.getText().trim(),
                        treatmentTaskID.getText().trim(),
                        treatmentStartTime.getText().trim()
                );

                manager.addTreatment(treatment);
                refreshAll();
                clearTreatmentFields();
                showMessage("Treatment added successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        updateButton.addActionListener(e -> {
            try {
                Treatments treatment = new Treatments(
                        treatmentID.getText().trim(),
                        treatmentAnimalID.getText().trim(),
                        treatmentTaskID.getText().trim(),
                        treatmentStartTime.getText().trim()
                );

                manager.updateTreatment(treatment);
                refreshAll();
                clearTreatmentFields();
                showMessage("Treatment updated successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            try {
                manager.deleteTreatment(treatmentID.getText().trim());
                refreshAll();
                clearTreatmentFields();
                showMessage("Treatment deleted successfully.");

            } catch (EWRException ex) {
                showError(ex.getMessage());
            }
        });

        clearButton.addActionListener(e -> clearTreatmentFields());

        return panel;
    }

    private JPanel createSchedulePanel() {
        JPanel panel = createMainPanel();

        JButton generateButton = createButton("Generate Schedule", PURPLE);
        scheduleArea = createTextArea();

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BACKGROUND);
        top.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel title = new JLabel("Treatment Schedule");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(NAVY);

        top.add(title, BorderLayout.WEST);
        top.add(generateButton, BorderLayout.EAST);

        panel.add(top, BorderLayout.NORTH);
        panel.add(createListPanel("Scheduled Treatments", scheduleArea), BorderLayout.CENTER);

        generateButton.addActionListener(e -> {
            try {
                manager.generateSchedule();
                displaySchedule();
                showMessage("Schedule generation completed.");

            } catch (RuntimeException ex) {
                showError("Could not generate schedule: " + ex.getMessage());
            }
        });

        return panel;
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 15));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(15, 20, 18, 20));
        return panel;
    }

    private JPanel createFormPanel(String title) {
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBackground(Color.WHITE);

        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(BLUE, 2),
                        title
                ),
                new EmptyBorder(10, 12, 10, 12)
        ));

        return form;
    }

    private void addField(JPanel panel, String label, JTextField field) {
        JLabel text = new JLabel(label);
        text.setFont(new Font("Arial", Font.BOLD, 13));

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(180, 32));

        panel.add(text);
        panel.add(field);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(145, 36));

        return button;
    }

    private JTextArea createTextArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setMargin(new Insets(10, 10, 10, 10));
        area.setBackground(Color.WHITE);

        return area;
    }

    private JPanel createListPanel(String title, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(BLUE, 2),
                        title
                ),
                new EmptyBorder(5, 5, 5, 5)
        ));

        panel.add(new JScrollPane(area), BorderLayout.CENTER);

        return panel;
    }

    private void displaySchedule() {
        scheduleArea.setText("");

        for (Treatments treatment : manager.getTreatments()) {
            Animals animal = manager.findAnimal(treatment.getAniID());
            Tasks task = manager.findTask(treatment.getTaskID());

            scheduleArea.append("Start Hour: " + treatment.getStartTime() + "\n");
            scheduleArea.append("Treatment ID: " + treatment.getTreatID() + "\n");

            if (animal != null) {
                scheduleArea.append("Animal: " + animal.getAnimalName() + "\n");
            }

            if (task != null) {
                scheduleArea.append("Task: " + task.getTaskDesc() + "\n");
                scheduleArea.append("Duration: " + task.getTaskDur() + " minutes\n");
            }

            scheduleArea.append("----------------------------------------\n");
        }

        if (manager.getTreatments().isEmpty()) {
            scheduleArea.setText("No treatments available.");
        }
    }

    private void refreshAll() {
        refreshAnimals();
        refreshTasks();
        refreshTreatments();
        refreshDashboard();
    }

    private void refreshAnimals() {
        animalArea.setText("");

        for (Animals animal : manager.getAnimals()) {
            animalArea.append(animal.toString() + "\n");
        }
    }

    private void refreshTasks() {
        taskArea.setText("");

        for (Tasks task : manager.getTasks()) {
            taskArea.append(task.toString() + "\n");
        }
    }

    private void refreshTreatments() {
        treatmentArea.setText("");

        for (Treatments treatment : manager.getTreatments()) {
            treatmentArea.append(treatment.toString() + "\n");
        }
    }

    private void refreshDashboard() {
        animalCount.setText(String.valueOf(manager.getAnimals().size()));
        taskCount.setText(String.valueOf(manager.getTasks().size()));
        treatmentCount.setText(String.valueOf(manager.getTreatments().size()));
    }

    private void clearAnimalFields() {
        animalID.setText("");
        animalName.setText("");
        animalSpecies.setText("");
    }

    private void clearTaskFields() {
        taskID.setText("");
        taskDesc.setText("");
        taskDuration.setText("");
        taskTime.setText("");
    }

    private void clearTreatmentFields() {
        treatmentID.setText("");
        treatmentAnimalID.setText("");
        treatmentTaskID.setText("");
        treatmentStartTime.setText("");
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
