package Service.impl;

import Dao.CarDao;
import Dao.Impl.CarDaoImpl;
import Service.CarService;
import models.Car;

import java.sql.PreparedStatement;
import java.util.List;

public class CarServiceImpl implements CarService {
    CarDao carDao = new CarDaoImpl();
    @Override
    public void createTableCars() {
carDao.createTableCars();
    }

    @Override
    public void insertCar(Car car) {
carDao.insertCar(car);
    }

    @Override
    public Car findCarById(Long id) {
      return carDao.findCarById(id);
    }

    @Override
    public void updateCar(Long id, Car car) {
carDao.updateCar(id, car);
    }

    @Override
    public void deleteCar(Long id) {
carDao.deleteCar(id);
    }

    @Override
    public List<Car> findAllCars() {
        return null;
    }

    @Override
    public List<Car> findCarsByYear(int year) {
        return null;
    }
}
