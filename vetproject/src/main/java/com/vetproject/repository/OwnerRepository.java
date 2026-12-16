package com.vetproject.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.vetproject.entity.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Long> {

}
