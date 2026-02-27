package uni.miskolc.java.Cars.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uni.miskolc.java.Cars.model.dto.ManufacturerDto;
import uni.miskolc.java.Cars.model.entity.Car;
import uni.miskolc.java.Cars.model.entity.Manufacturer;
import uni.miskolc.java.Cars.persist.ManufacturerRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class ManufacturerServiceImpl implements ManufacturerService {
    private ManufacturerRepository manufacturerRepository;
    @Autowired
    public ManufacturerServiceImpl(ManufacturerRepository manufacturerRepository){
        this.manufacturerRepository = manufacturerRepository;
        Manufacturer manufacturer = new Manufacturer();
        manufacturer.setName("Opel");
        manufacturer.setFounded(LocalDate.of(2025,1,1));
        saveManufacturer(manufacturer);

    }
    @Override
    public List<ManufacturerDto> listManufacturers() {
        List<Manufacturer> manufacturers = (List<Manufacturer>) manufacturerRepository.findAll();
        List<ManufacturerDto> manufacturerDtos = manufacturers.stream().map(ManufacturerDto::new).toList();
        return manufacturerDtos;
    }

    @Override
    public void saveManufacturer(Manufacturer manufacturer) {
        manufacturerRepository.save(manufacturer);
    }

    @Override
    public Manufacturer getManufacturer(int manufacturerId) {
        Manufacturer manufacturer = manufacturerRepository.findById(manufacturerId).get();
        return manufacturer;
    }
}
