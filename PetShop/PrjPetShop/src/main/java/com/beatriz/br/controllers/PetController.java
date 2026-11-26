
package com.beatriz.br.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.beatriz.br.entities.Pet;
import com.beatriz.br.services.PetService;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petservice;

    public PetController(PetService petservice) {
        this.petservice = petservice;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPet(@PathVariable Long id) {

        Pet pet = petservice.getPetById(id);

        if (pet != null) {
            return ResponseEntity.ok(pet);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Pet> getAllPets() {
        return petservice.getTodosPets();
    }

    @PostMapping
    public Pet createPet(
            @RequestParam("name") String name,
            @RequestParam("type") String type,
            @RequestParam("breed") String breed,
            @RequestParam("age") int age,
            @RequestParam("sex") String sex,
            @RequestParam("tutorName") String tutorName,
            @RequestParam("thumbnail") MultipartFile thumbnail)
            throws IOException {

        Pet pet = new Pet();

        pet.setName(name);
        pet.setType(type);
        pet.setBreed(breed);
        pet.setAge(age);
        pet.setSex(sex);
        pet.setTutorName(tutorName);
        pet.setThumbnail(thumbnail.getBytes());

        return petservice.salvarPet(pet);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pet> updatePet(
            @PathVariable Long id,
            @RequestParam("name") String name,
            @RequestParam("type") String type,
            @RequestParam("breed") String breed,
            @RequestParam("age") int age,
            @RequestParam("sex") String sex,
            @RequestParam("tutorName") String tutorName,
            @RequestParam(value = "thumbnail", required = false)
            MultipartFile thumbnail) throws IOException {

        Pet pet = petservice.getPetById(id);

        if (pet == null) {
            return ResponseEntity.notFound().build();
        }

        pet.setName(name);
        pet.setType(type);
        pet.setBreed(breed);
        pet.setAge(age);
        pet.setSex(sex);
        pet.setTutorName(tutorName);

        if (thumbnail != null && !thumbnail.isEmpty()) {
            pet.setThumbnail(thumbnail.getBytes());
        }

        return ResponseEntity.ok(petservice.salvarPet(pet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {

        Pet pet = petservice.getPetById(id);

        if (pet == null) {
            return ResponseEntity.notFound().build();
        }

        petservice.deletePet(id);

        return ResponseEntity.noContent().build();
    }

}
