package edu.itc.simplecrud.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCatRequest(

    @NotBlank
    @Size(min = 1, max = 100)
    String name
) {}
