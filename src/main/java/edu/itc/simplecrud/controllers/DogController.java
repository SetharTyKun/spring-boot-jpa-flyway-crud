package edu.itc.simplecrud.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.itc.simplecrud.dtos.CreateDogRequest;
import edu.itc.simplecrud.dtos.UpdateDogRequest;
import edu.itc.simplecrud.models.Dog;
import edu.itc.simplecrud.services.DogService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/dogs")
public class DogController {
    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    // GET all
    @GetMapping
    public List<Dog> findAll() {
        return dogService.findAll();
    }

    // GET one
    @GetMapping("/{id}")
    public Dog findOne(@PathVariable Long id) {
        return dogService.findById(id);
    }

    // POST
    @PostMapping
    public Map<String, Object> save(@Valid @RequestBody CreateDogRequest request) {
        return dogService.save(request);
    }

    // UPDATE
    @PatchMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody UpdateDogRequest request) {
        return dogService.update(id, request);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        return dogService.delete(id);
    }
}
