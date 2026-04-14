package org.example;

import Service.CarService;
import Service.impl.CarServiceImpl;
import config.JDBSConfig;
import models.Car;

import java.security.Provider;
import java.util.List;

public class App {
    public static void main (String[] args) {
        CarService carService = new CarServiceImpl();
//        carService.createTableCars();
      //  System.out.println(JDBSConfig.getConnection());
//carService.insertCar(new Car("BMW","M5",2024));
//        carService.findCarById(1L);//carService.updateCar(1L,new Car("BMW"));
  // carService.insertCar(new Car());

    }

}
