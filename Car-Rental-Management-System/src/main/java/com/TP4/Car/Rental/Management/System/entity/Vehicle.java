package com.TP4.Car.Rental.Management.System.entity;
import jakarta.persistence.*;
        import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private BigDecimal dailyRentalRate;
    private boolean available;
    private LocalDate lastServiceDate;

    // Constructeurs, getters et setters
    public Vehicle() {}

    public Vehicle(String brand, String model, BigDecimal dailyRentalRate, boolean available, LocalDate lastServiceDate) {
        this.brand = brand;
        this.model = model;
        this.dailyRentalRate = dailyRentalRate;
        this.available = available;
        this.lastServiceDate = lastServiceDate;
    }

    // Getters et setters (omis pour brièveté, mais nécessaires)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public BigDecimal getDailyRentalRate() { return dailyRentalRate; }
    public void setDailyRentalRate(BigDecimal dailyRentalRate) { this.dailyRentalRate = dailyRentalRate; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public LocalDate getLastServiceDate() { return lastServiceDate; }
    public void setLastServiceDate(LocalDate lastServiceDate) { this.lastServiceDate = lastServiceDate; }
}