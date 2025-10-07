package com.HospitalManagementSystem;

import com.HospitalManagementSystem.ui.HospitalManagementSystemGUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HospitalManagementSystemGUI().setVisible(true));
    }
}
