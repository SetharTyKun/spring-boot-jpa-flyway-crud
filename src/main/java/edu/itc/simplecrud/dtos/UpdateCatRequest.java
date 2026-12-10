package edu.itc.simplecrud.dtos;

import jakarta.validation.constraints.Size;

public record UpdateCatRequest (
    @Size(min = 1, max = 100)
    String name
) {}
