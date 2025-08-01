package com.example.healthcareagent.model;

public class AppointmentRequest {
    private String patientName;
    private String doctorName;
    private String dateTime;

    public AppointmentRequest() {}

    public AppointmentRequest(String patientName, String doctorName, String dateTime) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.dateTime = dateTime;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}

