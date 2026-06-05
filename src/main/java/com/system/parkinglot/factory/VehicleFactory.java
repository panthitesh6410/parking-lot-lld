package com.system.parkinglot.factory;

import com.system.parkinglot.entities.Bike;
import com.system.parkinglot.entities.Car;
import com.system.parkinglot.entities.Truck;
import com.system.parkinglot.entities.Vehicle;
import com.system.parkinglot.enums.VehicleType;

public class VehicleFactory {

    public static Vehicle getVehicle(VehicleType vehicleType, String vehicleNumber, String color){
        if(VehicleType.CAR.equals(vehicleType)){
            return new Car(vehicleNumber, color);
        } else if(VehicleType.BIKE.equals(vehicleType)){
            return new Bike(vehicleNumber, color);
        } else if(VehicleType.TRUCK.equals(vehicleType)){
            return new Truck(vehicleNumber, color);
        } else{
            throw new IllegalArgumentException("VehicleType not found - "+vehicleType);
        }
    }
}
