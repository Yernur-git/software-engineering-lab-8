package org.example.softwareengineeringlab7.services;

import org.example.softwareengineeringlab7.dto.CarDTO;
import org.example.softwareengineeringlab7.entities.Car;
import org.example.softwareengineeringlab7.repositories.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarServiceImplementation implements CarService {
    private final CarRepository carRepository;

    private CarDTO toDto(Car car) {
        return CarDTO.builder()
                .id(car.getId())
                .carBrand(car.getBrand())
                .carModel(car.getModel())
                .carYear(car.getYear())
                .carVolume(car.getVolume())
                .price(car.getPrice())
                .build();
    }

    private Car toEntity(CarDTO carDto) {
        Car car = new Car();
        car.setId(carDto.getId());
        car.setBrand(carDto.getCarBrand());
        car.setModel(carDto.getCarModel());
        car.setYear(carDto.getCarYear());
        car.setVolume(carDto.getCarVolume());
        car.setPrice(carDto.getPrice());
        return car;
    }

    @Override
    public List<CarDTO> getAllCars() {
        List<Car> cars = carRepository.findAll();
        return cars.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CarDTO getCarById(Long id) {
        Car car = carRepository.findById(id).orElse(null);
        if (car != null) {
            return toDto(car);
        }
        return null;
    }

    @Override
    public CarDTO addCar(CarDTO carDto) {
        Car car = toEntity(carDto);
        car.setId(null);
        Car savedCar = carRepository.save(car);
        return toDto(savedCar);
    }

    @Override
    public CarDTO updateCar(Long id, CarDTO carDto) {
        CarDTO checkCar = getCarById(id);
        if (Objects.isNull(checkCar)) {
            return null;
        }

        Car car = toEntity(carDto);
        car.setId(id);
        Car updatedCar = carRepository.save(car);

        return toDto(updatedCar);
    }

    @Override
    public boolean deleteCar(Long id) {
        CarDTO checkCar = getCarById(id);
        if (Objects.isNull(checkCar)) {
            return false;
        }

        carRepository.deleteById(id);
        return true;
    }
}