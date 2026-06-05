package com.system.parkinglot;

import com.system.parkinglot.core.ParkingLot;
import com.system.parkinglot.entities.Vehicle;
import com.system.parkinglot.enums.VehicleType;
import com.system.parkinglot.facade.ParkingLotFacade;
import com.system.parkinglot.factory.VehicleFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

@Slf4j
@SpringBootApplication
public class ParkingLotApplication {

    public static void main(String[] args) {
        // SpringApplication.run(ParkingLotApplication.class, args);

        // -------------- Pre-requisites -------------

        // created a parking lot with 3 slots:
        ParkingLotFacade parkingLotFacade = new ParkingLotFacade(new ParkingLot(3));

        // incoming vehicles to park:
        Vehicle car = VehicleFactory.getVehicle(VehicleType.CAR, "KA-001", "RED");
        Vehicle bike = VehicleFactory.getVehicle(VehicleType.BIKE, "KA-002", "BLUE");
        Vehicle truck = VehicleFactory.getVehicle(VehicleType.TRUCK, "KA-003", "RED");
        Vehicle trck2 = VehicleFactory.getVehicle(VehicleType.TRUCK, "KA-004", "RED");

        // -------------------------------------------


        // parking all vehicles success:
        parkingLotFacade.park(car);
        parkingLotFacade.park(bike);
        parkingLotFacade.park(truck);

        // testing - no space top part this.
        parkingLotFacade.park(trck2);

        // 1 vehicle got unparked, so try parking buffer vehicle - success

        parkingLotFacade.unpark("KA-002");
        parkingLotFacade.unpark("KA-001");

        parkingLotFacade.park(trck2);
        parkingLotFacade.unpark("KA-004");

        parkingLotFacade.getVehiileSlot("KA-001");
        parkingLotFacade.unpark("KA-003");
        parkingLotFacade.getVehiileSlot("KA-003");

//    Executor executor = Executors.newFixedThreadPool(2);
//    Thread t1 = new Thread(() -> parkingLotFacade.park(VehicleFactory.getVehicle(VehicleType.CAR, "KA-005", "RED")));
//    Thread t2 = new Thread(() -> parkingLotFacade.park(VehicleFactory.getVehicle(VehicleType.CAR, "KA-006", "RED")));
//    executor.execute(t1);
//    executor.execute(t2);

    }

}

