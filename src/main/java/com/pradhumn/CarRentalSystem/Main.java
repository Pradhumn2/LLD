package com.pradhumn.CarRentalSystem;

import java.time.LocalDate;
import java.util.List;

import com.pradhumn.CarRentalSystem.Models.Car;
import com.pradhumn.CarRentalSystem.Models.Customer;
import com.pradhumn.CarRentalSystem.Models.Reservation;
import com.pradhumn.CarRentalSystem.Service.CarRentalSystem;

public class Main {
    public static void main(String[] args) {
        CarRentalSystem carRentalSystem = CarRentalSystem.getInstance();

        // Add cars to rental system
        carRentalSystem.addCar("Toyota", "XYH001", 500);
        carRentalSystem.addCar("BMW", "PSA6201H", 3000);
        carRentalSystem.addCar("KIA", "TRT5098V", 2000);

        // Create customer
        Customer customer1 = new Customer("John Doe", "john@example.com", "DL1234");

        // Search for specific car
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(3);

        List<Car> cars = carRentalSystem.searchCars("Toyota", startDate, endDate);

        if(!cars.isEmpty()) {
            Car desiredCar = cars.getFirst();
            // Create reservation
            Reservation reservation = carRentalSystem.makeReservation(customer1, desiredCar, startDate, endDate);
            if (reservation != null) {
                // Process Payment
                boolean paymentSuccess = carRentalSystem.processPayment(reservation);
                if(paymentSuccess) {
                    System.out.println("Reservation successful. Reservation ID: " + reservation.getReservationId());
                } else {
                    System.out.println("Payment failed. Reservation canceled.");
                    carRentalSystem.cancelReservation(reservation.getReservationId());
                }
            } else {
                System.out.println("Selected car is not available for the given dates.");
            }

        } else {
            System.out.println("No available cars found for the given criteria.");
        }
    }
}
