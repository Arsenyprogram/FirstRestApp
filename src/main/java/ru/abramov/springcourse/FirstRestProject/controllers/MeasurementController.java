package ru.abramov.springcourse.FirstRestProject.controllers;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import ru.abramov.springcourse.FirstRestProject.dto.MeasurementDto;
import ru.abramov.springcourse.FirstRestProject.entity.Measurement;
import ru.abramov.springcourse.FirstRestProject.entity.Sensor;
import ru.abramov.springcourse.FirstRestProject.services.MeasurementService;
import ru.abramov.springcourse.FirstRestProject.services.SensorService;
import ru.abramov.springcourse.FirstRestProject.util.MeasurementErrorResponse;
import ru.abramov.springcourse.FirstRestProject.util.SensorFindError;

import java.util.List;
import java.util.stream.Collectors;

@RestController()
@RequestMapping("/measurements")
public class MeasurementController {
    private final MeasurementService measurementService;
    private final ModelMapper modelMapper;
    private final SensorService sensorService;


    @Autowired
    public MeasurementController(MeasurementService measurementService, ModelMapper modelMapper, SensorService sensorService) {
        this.measurementService = measurementService;

        this.modelMapper = modelMapper;
        this.sensorService = sensorService;
    }

    @GetMapping
    public List<MeasurementDto> findAll(){
        return measurementService.findAll().stream().map(measurement -> modelMapper.map(measurement, MeasurementDto.class)).collect(Collectors.toList());
    }

    @PostMapping("/add")
    public ResponseEntity<HttpStatus> add(@RequestBody @Valid MeasurementDto measurementDto) {

        Sensor sensor = sensorService.findByName(measurementDto.getSensor().getName()).orElseThrow(() -> new SensorFindError("Sensor not found"));
        Measurement measurement = modelMapper.map(measurementDto, Measurement.class);
        measurement.setSensor(sensor);
        measurementService.save(measurement);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @ExceptionHandler
    public ResponseEntity<MeasurementErrorResponse> handleException(MethodArgumentNotValidException e) {
        MeasurementErrorResponse measurementErrorResponse = new MeasurementErrorResponse(
                "Field should be correct",
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(measurementErrorResponse, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler
    public ResponseEntity<MeasurementErrorResponse> handleException(SensorFindError e) {
        MeasurementErrorResponse response = new MeasurementErrorResponse(
                e.getMessage(),
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/rainyDaysCount")
    public long getRainyDaysCount() {
        return measurementService.getRainyDaysCount();
    }


}
