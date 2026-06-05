package com.system.parkinglot.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class Truck extends Vehicle {
    private int cargoCapacity;

    public Truck(String vehicleNumber, String color){
        super(vehicleNumber, color);
    }
}
