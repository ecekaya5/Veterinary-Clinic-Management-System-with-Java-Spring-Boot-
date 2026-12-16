package com.vetproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vetproject.entity.Appointment;
import com.vetproject.entity.Pet;
import com.vetproject.repository.AppointmentRepository;
import com.vetproject.repository.PetRepository;

@Service
public class AppointmentService {

	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private PetRepository petRepository;

	public List<Appointment> getAllAppointments() {
		return appointmentRepository.findAll();
	}

	public Appointment getAppointmentById(Long id) {
		return appointmentRepository.findById(id).orElse(null);
	}

	public Appointment saveAppointment(Long petId, Appointment appointment) {
		Pet pet = petRepository.findById(petId).orElse(null);
		if (pet == null) {
			return null;
		}
		appointment.setPet(pet);
		return appointmentRepository.save(appointment);
	}

	public void deleteAppointment(Long id) {
		appointmentRepository.deleteById(id);
	}
}