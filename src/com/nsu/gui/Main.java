package com.nsu.gui;

import com.nsu.ewr.logic.EWRManager;
import com.nsu.ewr.logic.EWROperations;
import javax.swing.SwingUtilities;
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EWROperations manager = new EWRManager();
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}
