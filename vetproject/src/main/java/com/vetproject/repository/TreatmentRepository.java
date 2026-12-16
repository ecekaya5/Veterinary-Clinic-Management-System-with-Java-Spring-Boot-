package com.vetproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vetproject.entity.Treatment;

public interface TreatmentRepository extends JpaRepository<Treatment, Long> {
}