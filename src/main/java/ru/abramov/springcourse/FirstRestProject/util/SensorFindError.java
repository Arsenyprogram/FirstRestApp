package ru.abramov.springcourse.FirstRestProject.util;

public class SensorFindError extends RuntimeException {
    public SensorFindError(String message) {
        super(message);
    }
}
