package uni.miskolc.java.Cars.model.dto;

import uni.miskolc.java.Cars.model.entity.Car;

public class CarDto
{
    private String name;
    private int manufacturerId;
    private String color;

    public CarDto() {
    }

    public  CarDto(Car car) {
        this.name = car.getName();
        this.manufacturerId = car.getManufacturer().getId();
        this.color = car.getColor();
    }

    public CarDto(String name, int manufacturerId, String color) {
        this.name = name;
        this.manufacturerId = manufacturerId;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getManufacturerId() {
        return manufacturerId;
    }

    public void setManufacturerId(int manufacturerId) {
        this.manufacturerId = manufacturerId;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
