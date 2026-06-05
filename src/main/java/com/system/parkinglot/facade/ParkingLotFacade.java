package com.system.parkinglot.facade;

import com.system.parkinglot.core.ParkingLot;
import com.system.parkinglot.entities.Vehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
public class ParkingLotFacade {

    private final ParkingLot parkingLot;

    @Autowired
    public ParkingLotFacade(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public void park(Vehicle vehicle){
        parkingLot.park(vehicle);
    }


    public void unpark(String vehicleNumber){
        parkingLot.unPark(vehicleNumber);
    }

    public void getVehiileSlot(String vehicleNumber){
        try{
            log.info("Slot for vehicle {}: {}", vehicleNumber, parkingLot.getSlotByVehicleNumber(vehicleNumber));

        } catch (Exception e){
            log.error(e.getMessage());
        }
    }

}
