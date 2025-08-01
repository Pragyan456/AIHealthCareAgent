package com.example.healthcareagent.model;

public class AppointmentResponse {
    private String confirmationMessage;

    public AppointmentResponse() {}

    public AppointmentResponse(String confirmationMessage) {
        this.confirmationMessage = confirmationMessage;
    }

    public String getConfirmationMessage() {
        return confirmationMessage;
    }

    public void setConfirmationMessage(String confirmationMessage) {
        this.confirmationMessage = confirmationMessage;
    }
}

