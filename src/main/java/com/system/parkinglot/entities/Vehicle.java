package com.system.parkinglot.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

public class Vehicle {
    private String vehicleNumber;
    private String color;

    public Vehicle(String vehicleNumber, String color) {
        this.vehicleNumber = vehicleNumber;
        this.color = color;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }


    public String getColor() {
        return color;
    }

}
