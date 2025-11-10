package org.example.softwareengineeringlab7.controller;

import org.example.softwareengineeringlab7.dto.CarDTO;
import org.example.softwareengineeringlab7.services.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/cars")
public class CarController {

    private final CarService carService;

    @GetMapping
    public ResponseEntity<List<CarDTO>> getAllCars() {
        List<CarDTO> cars = carService.getAllCars();
        if (cars.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CarDTO> getCar(@PathVariable(value = "id") Long id) {
        CarDTO car = carService.getCarById(id);
        if (Objects.isNull(car)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(car);
    }

    @PostMapping
    public ResponseEntity<CarDTO> addCar(@RequestBody CarDTO carDto) {
        CarDTO createdCar = carService.addCar(carDto);
        return new ResponseEntity<>(createdCar, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<CarDTO> updateCar(@PathVariable(value = "id") Long id, @RequestBody CarDTO carDto) {
        CarDTO updatedCar = carService.updateCar(id, carDto);
        if (Objects.isNull(updatedCar)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedCar);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable(value = "id") Long id) {
        boolean deleted = carService.deleteCar(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
