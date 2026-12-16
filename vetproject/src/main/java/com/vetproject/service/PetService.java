package com.vetproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vetproject.entity.Owner;
import com.vetproject.entity.Pet;
import com.vetproject.repository.OwnerRepository;
import com.vetproject.repository.PetRepository;

@Service
public class PetService {

	@Autowired
	PetRepository petRepository;

	@Autowired
	OwnerRepository ownerRepository;

	public List<Pet> getAllPets() {
		return petRepository.findAll();
	}

	public Pet getPetById(Long id) {
		return petRepository.findById(id).orElse(null);
	}

	public Pet savePet(Long ownerId, Pet pet) {
		Owner owner = ownerRepository.findById(ownerId).orElse(null);
		if (owner == null) {
			return null;
		}
		pet.setOwner(owner);
		return petRepository.save(pet);
	}

	public void deletePet(Long id) {
		petRepository.deleteById(id);
	}
}