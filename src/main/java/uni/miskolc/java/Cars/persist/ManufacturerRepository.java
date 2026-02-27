package uni.miskolc.java.Cars.persist;

import org.springframework.data.repository.CrudRepository;
import uni.miskolc.java.Cars.model.entity.Manufacturer;

public interface ManufacturerRepository extends CrudRepository<Manufacturer, Integer> {
}
