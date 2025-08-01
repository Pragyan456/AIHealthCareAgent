package com.example.healthcareagent.service;

import com.example.healthcareagent.model.AppointmentRequest;
import com.example.healthcareagent.model.AppointmentResponse;
import org.springframework.ai.agent.api.Agent;
import org.springframework.ai.agent.api.AgentRequest;
import org.springframework.ai.agent.api.AgentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AgentService {
    @Autowired
    private Agent agent;

    public AppointmentResponse handleAppointmentRequest(AppointmentRequest request) {
        String prompt = String.format(
            "Schedule an appointment for %s with Dr. %s at %s.",
            request.getPatientName(), request.getDoctorName(), request.getDateTime()
        );
        AgentRequest agentRequest = new AgentRequest(prompt);
        AgentResponse agentResponse = agent.generate(agentRequest);
        String confirmation = agentResponse.getResult();
        return new AppointmentResponse(confirmation);
    }
}
