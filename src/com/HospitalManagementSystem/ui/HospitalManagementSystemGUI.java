package com.HospitalManagementSystem.ui;

import com.HospitalManagementSystem.dao.AppointmentDAO;
import com.HospitalManagementSystem.dao.DoctorDAO;
import com.HospitalManagementSystem.dao.PatientDAO;
import com.HospitalManagementSystem.models.Appointment;
import com.HospitalManagementSystem.models.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HospitalManagementSystemGUI extends JFrame {

    private final PatientDAO patientDAO = new PatientDAO();

    public HospitalManagementSystemGUI() {
        setTitle("Hospital Management System");
        setSize(500, 400);
        setLayout(new GridLayout(6, 1, 10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton addPatientBtn = new JButton("Add Patient");
        JButton viewPatientsBtn = new JButton("View Patients");
        JButton viewDoctorsBtn = new JButton("View Doctors");
        JButton addAppointmentBtn = new JButton("Add Appointment");
        JButton viewAppointmentsBtn = new JButton("View Appointments");
        JButton exitBtn = new JButton("Exit");

        add(addPatientBtn);
        add(viewPatientsBtn);
        add(viewDoctorsBtn);
        add(addAppointmentBtn);
        add(viewAppointmentsBtn);
        add(exitBtn);

        addPatientBtn.addActionListener(e -> addPatient());
        viewPatientsBtn.addActionListener(e -> viewPatients());
        viewDoctorsBtn.addActionListener(e -> viewDoctors());
        addAppointmentBtn.addActionListener(e -> addAppointment());
        viewAppointmentsBtn.addActionListener(e -> viewAppointments());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void addPatient() {
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();

        Object[] fields = {"Name:", nameField, "Age:", ageField, "Gender:", genderField};
        int option = JOptionPane.showConfirmDialog(this, fields, "Add Patient", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                Patient patient = new Patient(
                        nameField.getText(),
                        Integer.parseInt(ageField.getText()),
                        genderField.getText());

                boolean added = patientDAO.addPatient(patient);
                JOptionPane.showMessageDialog(this, added ? "Patient added!" : "Failed to add patient");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }

    private void viewPatients() {
        JFrame frame = new JFrame("View Patients");
        frame.setSize(600, 400);
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Gender"}, 0);
        JTable table = new JTable(model);

        patientDAO.getAllPatients().forEach(p -> model.addRow(new Object[]{
                p.getId(), p.getName(), p.getAge(), p.getGender()
        }));

        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

    private void viewDoctors() {
        JFrame frame = new JFrame("View Doctors");
        frame.setSize(600, 400);
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Name", "Specialization"}, 0);
        JTable table = new JTable(model);

        DoctorDAO.getAllDoctors().forEach(p -> model.addRow(new Object[]{
                p.getId(), p.getName(), p.getSpecialization()
        }));

        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

    private void addAppointment() {
        JTextField patientIDField = new JTextField();
        JTextField doctorIDField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] fields = {"Patient ID:", patientIDField, "Doctor ID:", doctorIDField, "Date (YYYY-MM-DD):", dateField};
        int option = JOptionPane.showConfirmDialog(this, fields, "Add Appointment", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                Appointment appointment = new Appointment(
                        Integer.parseInt(patientIDField.getText()),
                        Integer.parseInt(doctorIDField.getText()),
                        dateField.getText());

                boolean added = AppointmentDAO.bookAppointment(appointment);
                JOptionPane.showMessageDialog(this, added ? "Appointment added!" : "Failed to add appointment");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }

    private void viewAppointments() {
        JFrame frame = new JFrame("View Appointments");
        frame.setSize(600, 400);
        DefaultTableModel model = new DefaultTableModel(new String[]{"Patient ID", "Doctor ID", "Date"}, 0);
        JTable table = new JTable(model);

        AppointmentDAO.getAllAppointments().forEach(p -> model.addRow(new Object[]{
                p.getPatientId(), p.getDoctorId(), p.getAppointmentDate()
        }));

        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HospitalManagementSystemGUI().setVisible(true));
    }
}
