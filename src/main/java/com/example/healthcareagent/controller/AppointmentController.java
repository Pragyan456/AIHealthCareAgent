package com.example.healthcareagent.controller;

import com.example.healthcareagent.model.AppointmentRequest;
import com.example.healthcareagent.model.AppointmentResponse;
import com.example.healthcareagent.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent")
public class AppointmentController {

    @Autowired
    private AgentService agentService;

    @PostMapping("/schedule")
    public AppointmentResponse scheduleAppointment(@RequestBody AppointmentRequest request) {
        return agentService.handleAppointmentRequest(request);
    }
}

