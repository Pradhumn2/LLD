package com.pradhumn.CarRentalSystem.Models;

public class Car {
    private final String carType;
    private final String licensePlate;
    private final double rentalPricePerDay;
    private boolean available;

    public Car(String carType, String licensePlate, double rentalPricePerDay) {
        this.carType = carType;
        this.licensePlate = licensePlate;
        this.rentalPricePerDay = rentalPricePerDay;
        this.available = true;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getCarType() {
        return carType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
