package Dao.Impl;

import Dao.CarDao;
import config.JDBSConfig;
import models.Car;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDaoImpl implements CarDao {
    private final Connection connection = JDBSConfig.getConnection();

    @Override
    public void createTableCars() {
        try {
            Statement statement = connection.createStatement();
            statement.executeUpdate("create TABLE cars(" +
                    "id serial primary key , " +
                    "brand varchar , " +
                    "model varchar , " +
                    "year integer )"
            );
            System.out.println("Table is create ");
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
    }

    @Override
    public void insertCar(Car car) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("insert into car (brand,model,year) values (?,?,?)");
            preparedStatement.setString(1, car.getBrand());
            preparedStatement.setString(2, car.getModel());
            preparedStatement.setInt(3, car.getYear());
            preparedStatement.executeUpdate();
            System.out.println("inserted parameter in car ");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
        @Override
    public Car findCarById(Long id) {
        Car car = null;
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT * FROM car WHERE id = ?");
            preparedStatement.setLong(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                car.setId(resultSet.getLong("id"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setYear(resultSet.getInt("year"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return car;
    }

    @Override
    public void updateCar(Long id, Car car) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "update car set brand=?,model=?,year=? where id");
            preparedStatement.setString(1, car.getBrand());
            preparedStatement.setString(2, car.getModel());
            preparedStatement.setInt(3, car.getYear());
            //  preparedStatement.setLong(4, id);
            preparedStatement.executeUpdate();
            System.out.println("Car is update ");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    @Override
    public void deleteCar(Long id) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("delete  from car wher id=?");
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Car is delete ");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public List<Car> findAllCars() {
        List<Car> cars = new ArrayList<>();
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from car");
            while (resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getLong("id"));
                car.setBrand(resultSet.getString("Brand"));
                car.setModel(resultSet.getString("Model"));
                car.setYear(resultSet.getInt("Year"));
                cars.add(car);
                return cars;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return cars;
    }

    @Override
    public List<Car> findCarsByYear(int year) {
        List<Car> cars = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from cars where year =?");
            preparedStatement.setInt(1,year);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getLong("id"));
                car.setBrand(resultSet.getString("Brand"));
                car.setModel(resultSet.getString("Model"));
                car.setYear(resultSet.getInt("Year"));
                cars.add(car);
                return cars;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return cars;
    }



    }
