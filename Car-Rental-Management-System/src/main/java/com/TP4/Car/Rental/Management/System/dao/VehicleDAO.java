package com.TP4.Car.Rental.Management.System.dao;
import com.TP4.Car.Rental.Management.System.entity.Vehicle;
import java.util.List;

public interface VehicleDAO {
    List<Vehicle> findAll();
    Vehicle findById(Long id);
    void save(Vehicle vehicle);
    void delete(Long id);
    List<Vehicle> findAvailable();
}