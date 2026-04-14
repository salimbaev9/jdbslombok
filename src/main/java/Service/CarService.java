package Service;

import models.Car;

import java.util.List;

public interface CarService {
    void createTableCars();
    void  insertCar(Car car);
    Car findCarById(Long id);
    void updateCar(Long id, Car car);
    void deleteCar(Long id);
    List<Car> findAllCars();
    List<Car> findCarsByYear(int year);
}
