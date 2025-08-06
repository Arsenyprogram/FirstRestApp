package ru.abramov.springcourse.FirstRestProject.services;

import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.abramov.springcourse.FirstRestProject.entity.Measurement;
import ru.abramov.springcourse.FirstRestProject.repositories.MeasurementRepositories;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class MeasurementService {
    private final MeasurementRepositories measurementRepositories;

    @Autowired
    public MeasurementService(MeasurementRepositories measurementRepositories) {
        this.measurementRepositories = measurementRepositories;
    }


    public List<Measurement> findAll() {
        return measurementRepositories.findAll();
    }

    @Transactional
    public void save(Measurement measurement) {
        measurementRepositories.save(measurement);
    }

    public long getRainyDaysCount() {
        return measurementRepositories.findAll().stream()
                .filter(Measurement::isRaining)
                .count();
    }
}
