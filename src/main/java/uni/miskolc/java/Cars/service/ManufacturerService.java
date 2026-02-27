package uni.miskolc.java.Cars.service;

import uni.miskolc.java.Cars.model.dto.ManufacturerDto;
import uni.miskolc.java.Cars.model.entity.Manufacturer;

import java.util.List;

public interface ManufacturerService {
    List<ManufacturerDto> listManufacturers();
    void saveManufacturer(Manufacturer manufacturer);
    Manufacturer getManufacturer(int manufacturerId);
}
