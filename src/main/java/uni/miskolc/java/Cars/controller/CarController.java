package uni.miskolc.java.Cars.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import uni.miskolc.java.Cars.model.dto.CarDto;
import uni.miskolc.java.Cars.model.entity.Car;
import uni.miskolc.java.Cars.service.CarService;

@RestController
public class CarController {
    @Autowired
    private CarService carService;

    @PostMapping("/AddCar")
    public void SaveCar(CarDto car) {
        carService.SaveCar(car);
    }
}
