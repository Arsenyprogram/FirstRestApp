package ru.abramov.springcourse.FirstRestProject.controllers;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Valid;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import ru.abramov.springcourse.FirstRestProject.dto.SensorDto;
import ru.abramov.springcourse.FirstRestProject.entity.Sensor;
import ru.abramov.springcourse.FirstRestProject.services.SensorService;
import ru.abramov.springcourse.FirstRestProject.util.SensorErrorResponse;


import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sensors")
public class SensorController {

    private final SensorService sensorService;
    private final ModelMapper modelMapper;
    @Autowired
    public SensorController(SensorService sensorService, ModelMapper modelMapper) {
        this.sensorService = sensorService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/registration")
    public ResponseEntity<HttpStatus> register(@RequestBody @Valid SensorDto sensorDto) {


        Sensor sensor = modelMapper.map(sensorDto, Sensor.class);
        sensorService.save(sensor);
        return ResponseEntity.ok(HttpStatus.OK);

    }
    @GetMapping
    public List<SensorDto> getAllSensors() {
        return sensorService.findAll().stream().map(person -> modelMapper.map(person, SensorDto.class)).collect(Collectors.toList());
    }

    @ExceptionHandler
    public ResponseEntity<SensorErrorResponse> handleException(DataIntegrityViolationException e) {
        SensorErrorResponse sensorErrorResponse = new SensorErrorResponse(
                "name should be unique",
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(sensorErrorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler
    public ResponseEntity<SensorErrorResponse> handleException(MethodArgumentNotValidException e) {
        SensorErrorResponse sensorErrorResponse = new SensorErrorResponse(
                "Name should not be empty or size between 3 and 30",
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(sensorErrorResponse, HttpStatus.BAD_REQUEST);
    }


}
