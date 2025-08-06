package ru.abramov.springcourse.FirstRestProject.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.abramov.springcourse.FirstRestProject.entity.Sensor;

import java.util.Optional;

public interface SensorRepositories extends JpaRepository<Sensor, Integer> {

    Optional<Sensor> findByName(String name);
}
