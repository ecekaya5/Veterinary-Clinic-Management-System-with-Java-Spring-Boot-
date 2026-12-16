package com.vetproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vetproject.entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}