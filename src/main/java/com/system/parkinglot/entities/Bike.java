package com.system.parkinglot.entities;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
public class Bike extends Vehicle {
    private int engineCC;

    public Bike(String vehicleNumber, String color){
        super(vehicleNumber, color);
    }
}
