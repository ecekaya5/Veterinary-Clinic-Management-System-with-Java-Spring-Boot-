package com.vetproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vetproject.entity.Pet;
import com.vetproject.service.PetService;

@RestController
@RequestMapping("/pets")
@CrossOrigin(origins = "*")
public class PetController {
	@Autowired
	PetService petService;

	@GetMapping
	List<Pet> getPets() {
		return petService.getAllPets();
	}

	@GetMapping("/{id}")
	Pet getPet(@PathVariable Long id) {
		return petService.getPetById(id);
	}

	@PostMapping("/{ownerId}")
	Pet newPet(@PathVariable Long ownerId, @RequestBody Pet pet) {
		return petService.savePet(ownerId, pet);
	}

	@DeleteMapping("/{id}")
	String deletePet(@PathVariable Long id) {
		petService.deletePet(id);
		return "Pet deleted!";
	}
}