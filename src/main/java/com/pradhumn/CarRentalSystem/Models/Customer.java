package com.pradhumn.CarRentalSystem.Models;

@SuppressWarnings("unused")
public class Customer {
    private final String Name;
    private final String Contact;
    private final String drivingLicenseNumber;

    public Customer(String name, String contact, String licenseNumber) {
        this.Name = name;
        this.Contact = contact;
        this.drivingLicenseNumber = licenseNumber;
    }

    public String getName() {
        return Name;
    }
}
