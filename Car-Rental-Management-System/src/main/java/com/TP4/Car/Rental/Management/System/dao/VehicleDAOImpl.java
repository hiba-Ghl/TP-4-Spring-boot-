package com.TP4.Car.Rental.Management.System.dao;
import com.TP4.Car.Rental.Management.System.entity.Vehicle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class VehicleDAOImpl implements VehicleDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Vehicle> findAll() {
        TypedQuery<Vehicle> query = entityManager.createQuery("SELECT v FROM Vehicle v", Vehicle.class);
        return query.getResultList();
    }

    @Override
    public Vehicle findById(Long id) {
        return entityManager.find(Vehicle.class, id);
    }

    @Override
    public void save(Vehicle vehicle) {
        if (vehicle.getId() == null) {
            entityManager.persist(vehicle);
        } else {
            entityManager.merge(vehicle);
        }
    }

    @Override
    public void delete(Long id) {
        Vehicle vehicle = findById(id);
        if (vehicle != null) {
            entityManager.remove(vehicle);
        }
    }

    @Override
    public List<Vehicle> findAvailable() {
        TypedQuery<Vehicle> query = entityManager.createQuery("SELECT v FROM Vehicle v WHERE v.available = true", Vehicle.class);
        return query.getResultList();
    }
}
