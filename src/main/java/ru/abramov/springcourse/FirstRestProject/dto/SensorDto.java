package ru.abramov.springcourse.FirstRestProject.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class SensorDto {
    @Size(min = 3, max = 30, message = "Name should be between 3 and 30")
    @NotEmpty(message = "Name should not be empty")

    private String name;

    public SensorDto(String name) {
        this.name = name;
    }

    public SensorDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
