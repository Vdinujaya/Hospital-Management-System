package com.HospitalManagementSystem.models;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private String appointmentDate;

    public Appointment(int id, int patientId, int doctorId, String appointmentDate) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
    }

    public Appointment(int patientId, int doctorId, String appointmentDate) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
    }

    // Getters & Setters
    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getAppointmentDate() { return appointmentDate; }

    public void setPatientId(int patientId) { this.patientId = patientId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }

    @Override
    public String toString() {
        return String.format("Appointment[id=%d, patientId=%d, doctorId=%d, date=%s]",
                id, patientId, doctorId, appointmentDate);
    }
}
