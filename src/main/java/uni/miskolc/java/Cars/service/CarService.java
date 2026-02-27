package uni.miskolc.java.Cars.service;

import uni.miskolc.java.Cars.model.dto.CarDto;
import uni.miskolc.java.Cars.model.entity.Car;

import java.util.List;

public interface CarService {
    void SaveCar(CarDto car);
    List<Car> listCars(int manufacturerId);
}
