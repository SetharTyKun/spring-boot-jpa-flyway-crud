package edu.itc.simplecrud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.itc.simplecrud.models.Dog;

public interface DogRepository extends JpaRepository<Dog, Long> {}


// Without writing any code, we have these already:
// findAll()	returns a List<Dog> of every dog
// findById(id)	returns an Optional<Dog>
// save(dog)	inserts a new dog or updates an existing one
// deleteById(id)	deletes by id
// existsById(id)	true or false
// count()	how many dogs