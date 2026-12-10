package edu.itc.simplecrud.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import edu.itc.simplecrud.dtos.CreateCatRequest;
import edu.itc.simplecrud.dtos.UpdateCatRequest;
import edu.itc.simplecrud.models.Cat;
import edu.itc.simplecrud.repositories.CatRepository;

@Service 
public class CatService {
    private final CatRepository catRepository;

    public CatService(CatRepository catRepository) {
        this.catRepository = catRepository;
    }

    // GET all
    public List<Cat> findAll() {
        return catRepository.findAll();
    }

    // GET one
    public Cat findById(Long id) {
        Cat cat = catRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cat not found"));
        return cat;
    }

    // POST
    public Cat save(CreateCatRequest request) {
        Cat cat = new Cat();    // entity state is currently transient
        cat.setName(request.name());
        catRepository.save(cat);
        return cat;
    }

    // UPDATE
    public Cat update(Long id, UpdateCatRequest request) {
        Cat cat = findById(id);

        if(request.name() != null) {
            cat.setName(request.name());
        }

        catRepository.save(cat);
        return cat;
    }

    // DELETE
    public Cat delete(Long id) {
        Cat cat = findById(id);
        catRepository.delete(cat);
        return cat;
    }
}
