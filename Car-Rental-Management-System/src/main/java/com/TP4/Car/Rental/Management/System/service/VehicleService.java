package com.TP4.Car.Rental.Management.System.service;
import com.TP4.Car.Rental.Management.System.dao.VehicleDAO;
import com.TP4.Car.Rental.Management.System.entity.Vehicle;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class VehicleService {
    private final VehicleDAO vehicleDAO;

    public VehicleService(VehicleDAO vehicleDAO) {
        this.vehicleDAO = vehicleDAO;
    }

    public List<Vehicle> findAll() {
        return vehicleDAO.findAll();
    }

    public Vehicle findById(Long id) {
        return vehicleDAO.findById(id);
    }

    public void save(Vehicle vehicle) {
        vehicleDAO.save(vehicle);
    }

    public void delete(Long id) {
        vehicleDAO.delete(id);
    }

    public List<Vehicle> findAvailable() {
        return vehicleDAO.findAvailable();
    }
}
