package com.beatriz.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.beatriz.br.entities.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}
