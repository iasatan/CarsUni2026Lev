package uni.miskolc.java.Cars.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uni.miskolc.java.Cars.model.dto.CarDto;
import uni.miskolc.java.Cars.model.entity.Car;
import uni.miskolc.java.Cars.model.entity.Manufacturer;
import uni.miskolc.java.Cars.persist.CarRepository;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    @Autowired
    private CarRepository carRepository;
    @Autowired
    private  ManufacturerService manufacturerService;

    @Override
    public void SaveCar(CarDto car) {
        Car newCar = new Car();
        newCar.setName(car.getName());
        newCar.setColor(car.getColor());
        Manufacturer manufacturer = manufacturerService.getManufacturer(car.getManufacturerId());
        newCar.setManufacturer(manufacturer);
        carRepository.save(newCar);

    }

    @Override
    public List<Car> listCars(int manufacturerId) {
        List<Car> cars = carRepository.findAllByManufacturerId(manufacturerId);
        return cars;
    }
}
