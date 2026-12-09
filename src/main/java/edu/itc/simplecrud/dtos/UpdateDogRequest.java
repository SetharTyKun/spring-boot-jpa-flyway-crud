package edu.itc.simplecrud.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record UpdateDogRequest(

    @Size(min = 1, max = 100, message = "name must be 1 to 100 characters")
    String name,

    @Min(value = 0, message = "age must not be negative")
    @Max(value = 30, message = "age must be at most 30")
    Integer age
) {}
