package org.example.softwareengineeringlab7.services;

import org.example.softwareengineeringlab7.dto.CarDTO;
import java.util.List;

public interface CarService {

    List<CarDTO> getAllCars();

    CarDTO getCarById(Long id);

    CarDTO addCar(CarDTO carDto);

    CarDTO updateCar(Long id, CarDTO carDto);

    boolean deleteCar(Long id);
}