package com.system.parkinglot.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class Car extends Vehicle{
    private int noOfSeats;

    public Car(String vehicleNumber, String color){
        super(vehicleNumber, color);
    }


}
