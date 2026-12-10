package edu.itc.simplecrud.services;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import edu.itc.simplecrud.dtos.CreateDogRequest;
import edu.itc.simplecrud.dtos.UpdateDogRequest;
import edu.itc.simplecrud.models.Dog;
import edu.itc.simplecrud.repositories.DogRepository;
import jakarta.transaction.Transactional;

@Service
public class DogService {
    private final DogRepository dogRepository;

    public DogService(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }

    // GET all
    public List<Dog> findAll() {
        return dogRepository.findAll();
    }

    // GET one
    public Dog findById(Long id) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dog not found"));
        return dog;
    }

    // POST
    public Map<String, Object> save(CreateDogRequest request) {
        Dog dog = new Dog();
        dog.setName(request.name());
        dog.setAge(request.age());
        dogRepository.save(dog);

        return Map.of(
            "message", "Created successfully",
            "result", dog
        );
    }

    // UPDATE
    public Map<String, Object> update(Long id, UpdateDogRequest request) {
        Dog dog = findById(id);

        if (request.name() != null) {
            dog.setName(request.name());
        }
        if (request.age() != null) {
            dog.setAge(request.age());
        }

        dogRepository.save(dog);

        return Map.of(
            "message", String.format("Dog with id %d updated successfully", dog.getId()),
            "result", dog
        );
    }

    // Alternative way UPDATE
    // Using Transactional + Dirty checking from Hibernate
    // @Transactional
    // public Map<String, Object> update(Long id, UpdateDogRequest request) {
    //     Dog dog = findById(id);              // managed + snapshot taken
    //     if (request.name() != null) dog.setName(request.name());
    //     if (request.age() != null)  dog.setAge(request.age());
    //     // no save() needed: flush compares dog with snapshot -> UPDATE
    //     return Map.of("message", String.format("Dog with id %d updated successfully", dog.getId()), "result", dog);
    // }
    
    // DELETE
    public Map<String, Object> delete(Long id) {
        Dog dog = findById(id);
        dogRepository.delete(dog);
        return Map.of(
            "message", String.format("Dog with id %d deleted successfully", dog.getId()),
            "result", dog
        );
    }
}
