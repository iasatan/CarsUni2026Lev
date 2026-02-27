package uni.miskolc.java.Cars.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import uni.miskolc.java.Cars.model.dto.ManufacturerDto;
import uni.miskolc.java.Cars.model.entity.Manufacturer;
import uni.miskolc.java.Cars.service.ManufacturerService;

import java.util.List;

@RestController
public class ManufacturerController {
    @Autowired
    private ManufacturerService manufacturerService;

    @RequestMapping(value = "/manufacturers", method = RequestMethod.GET)
    public List<ManufacturerDto> GetAllManufacturers() {
        return manufacturerService.listManufacturers();
    }
}
