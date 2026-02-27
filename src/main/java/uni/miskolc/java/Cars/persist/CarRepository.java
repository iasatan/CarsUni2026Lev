package uni.miskolc.java.Cars.persist;

import org.springframework.data.repository.CrudRepository;
import uni.miskolc.java.Cars.model.entity.Car;

import java.util.List;

public interface CarRepository extends CrudRepository<Car, Integer> {
    List<Car> findAllByManufacturerId(Integer manufacturerId);
}
