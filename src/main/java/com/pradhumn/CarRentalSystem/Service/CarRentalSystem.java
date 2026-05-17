package com.pradhumn.CarRentalSystem.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import com.pradhumn.CarRentalSystem.Models.Car;
import com.pradhumn.CarRentalSystem.Models.Customer;
import com.pradhumn.CarRentalSystem.Models.Reservation;
import com.pradhumn.CarRentalSystem.Payment.CreditCardPaymentProcessor;
import com.pradhumn.CarRentalSystem.Payment.PaymentProcessor;

public class CarRentalSystem {
    private static CarRentalSystem carRentalSystem;
    Map<String, Car> cars;
    Map<String, Reservation> reservations;
    PaymentProcessor paymentProcessor;

    private CarRentalSystem () {
        cars = new ConcurrentHashMap<>();
        reservations = new ConcurrentHashMap<>();
        paymentProcessor = new CreditCardPaymentProcessor();
    }

    public static synchronized CarRentalSystem getInstance() {
        if(carRentalSystem == null) {
            carRentalSystem = new CarRentalSystem();
        }
        return carRentalSystem;
    }

    public void addCar (String carType, String licensePlateNumber, double rentalPricePerDay) {
        Car car = new Car(carType, licensePlateNumber, rentalPricePerDay);
        cars.put(car.getLicensePlate(), car);
    }

    public void removeCar (String licensePlate) {
        cars.remove(licensePlate);
    }

    public List<Car> searchCars(String model, LocalDate starDate, LocalDate endDate) {
        List<Car> list = new ArrayList<>();
        for(Car car : cars.values()) {
            if(car.getCarType().equals(model) && isCarAvailable(car, starDate, endDate)) {
                list.add(car);
            }
        }
        return list;
    }

    private boolean isCarAvailable(Car car, LocalDate startDate, LocalDate endDate) {
        for (Reservation reservation : reservations.values()) {
            if (reservation.getCar().equals(car)) {
                if (startDate.isBefore(reservation.getEndDate()) && endDate.isAfter(reservation.getStartDate())) {
                    return false;
                }
            }
        }
        return true;
    }

    public synchronized Reservation makeReservation (Customer customer, Car car, LocalDate startDate, LocalDate endDate) {
        if (isCarAvailable(car, startDate, endDate)) {
            String reservationId = generateReservationId();
            Reservation reservation = new Reservation(reservationId, customer, car, startDate, endDate);
            reservations.put(reservationId, reservation);
            car.setAvailable(false);
            return reservation;
        }
        return null;
    }

    public synchronized void cancelReservation (String reservationId) {
        Reservation reservation = reservations.remove(reservationId);
        if(reservation != null) {
            reservation.getCar().setAvailable(true);
        }
    }

    public boolean processPayment (Reservation reservation) {
        return paymentProcessor.processPayment(reservation.getTotalPrice());
    }

    private String generateReservationId() {
        return "RES" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
