package Dao;

import models.Car;

import java.sql.SQLException;
import java.util.List;

public interface CarDao {
    void createTableCars();
   void  insertCar(Car car);
    Car findCarById(Long id) ;
    void updateCar(Long id, Car car);
    void deleteCar(Long id);
    List<Car> findAllCars();
    List<Car> findCarsByYear(int year);
}
