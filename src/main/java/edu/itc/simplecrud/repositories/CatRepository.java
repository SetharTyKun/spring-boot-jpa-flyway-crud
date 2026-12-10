package edu.itc.simplecrud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.itc.simplecrud.models.Cat;

public interface CatRepository extends JpaRepository<Cat, Long>  {}
