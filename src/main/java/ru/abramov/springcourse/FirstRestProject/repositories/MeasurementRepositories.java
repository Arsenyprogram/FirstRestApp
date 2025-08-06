package ru.abramov.springcourse.FirstRestProject.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.abramov.springcourse.FirstRestProject.entity.Measurement;

public interface MeasurementRepositories extends JpaRepository<Measurement, Integer> {
}
