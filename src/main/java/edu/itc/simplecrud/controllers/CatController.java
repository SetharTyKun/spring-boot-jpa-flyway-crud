package edu.itc.simplecrud.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.itc.simplecrud.dtos.CreateCatRequest;
import edu.itc.simplecrud.dtos.UpdateCatRequest;
import edu.itc.simplecrud.models.Cat;
import edu.itc.simplecrud.services.CatService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cats")
public class CatController {
    private final CatService catService;

    public CatController(CatService catService) {
        this.catService = catService;
    }

    // GET all
    @GetMapping
    public List<Cat> findAll() {
        return catService.findAll();
    }

    // GET one
    @GetMapping("/{id}")
    public Cat findById(@PathVariable Long id) {
        return catService.findById(id);
    }

    // POST
    @PostMapping
    public Cat save(@Valid @RequestBody CreateCatRequest request) {
        return catService.save(request);
    }

    // UPDATE
    @PatchMapping("/{id}")
    public Cat update(@PathVariable Long id, @Valid @RequestBody UpdateCatRequest request) {
        return catService.update(id, request);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public Cat delete(@PathVariable Long id) {
        return catService.delete(id);
    }
}
