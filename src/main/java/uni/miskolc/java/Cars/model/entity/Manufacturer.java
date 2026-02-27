package uni.miskolc.java.Cars.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Manufacturer {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
        private int id;
        private String name;
        private LocalDate founded;
        @OneToMany(mappedBy = "manufacturer")
        private List<Car> cars;

        public Manufacturer() {
        }

        public Manufacturer(int id, String name, LocalDate founded) {
            this.id = id;
            this.name = name;
            this.founded = founded;
        }

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public LocalDate getFounded() {
            return founded;
        }

    public void setFounded(LocalDate founded) {
        this.founded = founded;
    }
}
