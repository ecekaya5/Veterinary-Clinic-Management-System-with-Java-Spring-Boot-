package com.vetproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vetproject.entity.Owner;
import com.vetproject.repository.OwnerRepository;

@Service
public class OwnerService {

	@Autowired
	private OwnerRepository ownerRepository;

	public List<Owner> getAllOwners() {
		return ownerRepository.findAll();
	}

	public Owner getOwnerById(Long id) {
		return ownerRepository.findById(id).orElse(null);
	}

	public Owner saveOwner(Owner owner) {
		return ownerRepository.save(owner);
	}

	public void deleteOwner(Long id) {
		ownerRepository.deleteById(id);
	}
}