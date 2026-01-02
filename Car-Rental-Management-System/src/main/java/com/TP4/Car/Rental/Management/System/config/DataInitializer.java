package com.TP4.Car.Rental.Management.System.config;
import com.TP4.Car.Rental.Management.System.entity.Vehicle;
import com.TP4.Car.Rental.Management.System.service.VehicleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {
    private final VehicleService vehicleService;

    public DataInitializer(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @Override
    public void run(String... args) throws Exception {
        vehicleService.save(new Vehicle("Toyota", "Corolla", BigDecimal.valueOf(50.00), true, LocalDate.of(2023, 10, 1)));
        vehicleService.save(new Vehicle("Ford", "Fiesta", BigDecimal.valueOf(45.00), false, LocalDate.of(2023, 9, 15)));
        vehicleService.save(new Vehicle("BMW", "X3", BigDecimal.valueOf(80.00), true, LocalDate.of(2023, 11, 5)));
    }
}