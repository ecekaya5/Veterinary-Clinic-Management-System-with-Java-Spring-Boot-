package com.vetproject.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vetproject.entity.Appointment;
import com.vetproject.entity.Treatment;
import com.vetproject.service.TreatmentService;

@RestController
@RequestMapping("/treatments")
@CrossOrigin(origins = "*")
public class TreatmentController {

    @Autowired
    private TreatmentService treatmentService;

    @GetMapping
    public List<Treatment> getTreatments() {
        return treatmentService.getAllTreatments();
    }

    @PostMapping
    public Treatment createTreatment(@RequestBody Treatment treatment) {
        return treatmentService.saveTreatment(treatment);
    }

    @PostMapping("/assign/{appointmentId}/{treatmentId}")
    public Appointment assignTreatment(@PathVariable Long appointmentId, @PathVariable Long treatmentId) {
        return treatmentService.assignTreatmentToAppointment(appointmentId, treatmentId);
    }
}