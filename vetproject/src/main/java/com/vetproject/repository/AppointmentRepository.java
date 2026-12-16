package com.vetproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vetproject.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByPetId(Long petId);

}