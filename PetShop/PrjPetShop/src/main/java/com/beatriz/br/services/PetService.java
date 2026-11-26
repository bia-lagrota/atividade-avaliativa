
package com.beatriz.br.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.beatriz.br.entities.Pet;
import com.beatriz.br.repository.PetRepository;

@Service
public class PetService {

    private final PetRepository petrepository;

    public PetService(PetRepository petrepository) {
        this.petrepository = petrepository;
    }

    public Pet getPetById(Long id) {
        return petrepository.findById(id).orElse(null);
    }

    public List<Pet> getTodosPets() {
        return petrepository.findAll();
    }

    public Pet salvarPet(Pet pet) {
        return petrepository.save(pet);
    }

    public void deletePet(Long id) {
        petrepository.deleteById(id);
    }

}
