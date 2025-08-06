package ru.abramov.springcourse.FirstRestProject.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.abramov.springcourse.FirstRestProject.entity.Sensor;
import ru.abramov.springcourse.FirstRestProject.repositories.SensorRepositories;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class SensorService {
    private final SensorRepositories sensorRepositories;

    @Autowired
    public SensorService(SensorRepositories sensorRepositories) {
        this.sensorRepositories = sensorRepositories;
    }

    public Optional<Sensor> findByName(String name){
        return sensorRepositories.findByName(name);
    }

    public List<Sensor> findAll(){
        return sensorRepositories.findAll();
    }
    @Transactional
    public void save(Sensor sensor){
        sensorRepositories.save(sensor);
    }
}
