package uni.miskolc.java.Cars.model.dto;

import jakarta.persistence.OneToMany;
import uni.miskolc.java.Cars.model.entity.Car;
import uni.miskolc.java.Cars.model.entity.Manufacturer;

import java.time.LocalDate;
import java.util.List;

public class ManufacturerDto {
    public int id;
    public String name;
    public LocalDate founded;
    public List<CarDto> cars;

    public ManufacturerDto() {
    }

    public ManufacturerDto(Manufacturer manufacturer) {
        this.id = manufacturer.getId();
        this.name = manufacturer.getName();
        this.founded = manufacturer.getFounded();
        this.cars = manufacturer.getCars().stream()
                .map(CarDto::new)
                .toList();
    }

    public ManufacturerDto(int id, String name, LocalDate founded, List<CarDto> cars) {
        this.id = id;
        this.name = name;
        this.founded = founded;
        this.cars = cars;
    }
}
