package com.vetproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vetproject.entity.Appointment;
import com.vetproject.entity.Treatment;
import com.vetproject.repository.AppointmentRepository;
import com.vetproject.repository.TreatmentRepository;

@Service
public class TreatmentService {

	@Autowired
	private TreatmentRepository treatmentRepository;

	@Autowired
	private AppointmentRepository appointmentRepository;

	public List<Treatment> getAllTreatments() {
		return treatmentRepository.findAll();
	}

	public Treatment getTreatmentById(Long id) {
		return treatmentRepository.findById(id).orElse(null);
	}

	public Treatment saveTreatment(Treatment treatment) {
		return treatmentRepository.save(treatment);
	}

	public Appointment assignTreatmentToAppointment(Long appointmentId, Long treatmentId) {
		Appointment appointment = appointmentRepository.findById(appointmentId).orElse(null);
		Treatment treatment = treatmentRepository.findById(treatmentId).orElse(null);
		if (appointment == null || treatment == null) {
			return null;
		}
		appointment.getTreatments().add(treatment);
		return appointmentRepository.save(appointment);
	}

	public void deleteTreatment(Long id) {
		treatmentRepository.deleteById(id);
	}
}