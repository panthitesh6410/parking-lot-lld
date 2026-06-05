package com.system.parkinglot.core;

import com.system.parkinglot.entities.Slot;
import com.system.parkinglot.entities.Vehicle;
import com.system.parkinglot.enums.SlotStatus;
import com.system.parkinglot.exceptions.VehicleNotFoundException;
import com.system.parkinglot.services.SlotLockManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

@Slf4j
public class ParkingLot {

    private int capacity;
    private Map<Integer, Slot> slots;
    private Map<String, Integer> vehicleToSlotMap;
    PriorityQueue<Integer> availSlotsToAssign;

    private final SlotLockManager slotLockManager;

    @Autowired
    public ParkingLot(int capacity) {
        this.capacity = capacity;
        this.slots = new HashMap<>();
        this.availSlotsToAssign = new PriorityQueue<>();  // min-heap for sequential
        for (int i = 0; i < this.capacity; i++) {
            availSlotsToAssign.add(i);
            // slots.put(i, new Slot(i, SlotStatus.IDLE));
        }
        this.vehicleToSlotMap = new HashMap<>();
        this.slotLockManager = new SlotLockManager();
    }

    public void park(Vehicle vehicle) {
            if (slots.size() < capacity) {
                int slotId = availSlotsToAssign.poll(); // Get the next available slot...
                Slot slot = new Slot(slotId, SlotStatus.IDLE);
                try{
                    boolean isLockAquired = slotLockManager.lockSlot(slotId);
                    if(SlotStatus.BOOKED.equals(slot.getSlotStatus())||!isLockAquired){
                        log.error("Slot cannot be locked for {}! SLot Already booked.", vehicle.getVehicleNumber());
                    }
                    slot.setVehicle(vehicle);
                    slot.setSlotStatus(SlotStatus.BOOKED);
                    slots.put(slot.getSlotId(), slot);
                    vehicleToSlotMap.put(vehicle.getVehicleNumber(), slotId);
                    log.info("Parked vehicle {} at slot {}", vehicle.getVehicleNumber(), slotId);
                } finally {
                    slotLockManager.unlockSlot(slotId);
                }
            } else {
                log.error("Parking lot is full. Cannot park vehicle {}", vehicle.getVehicleNumber());
            }
    }

    public void unPark(String vehicleNumber) {
        if(vehicleToSlotMap.containsKey(vehicleNumber)) {
            int slotId = vehicleToSlotMap.get(vehicleNumber);
            Slot slot = slots.get(slotId);
            slot.setVehicle(null);
            slot.setSlotStatus(SlotStatus.IDLE);
            slots.put(slotId, slot);

            // removing from queue and map to release slot for other vehicles:
            vehicleToSlotMap.remove(vehicleNumber);
            slots.remove(slotId);


            availSlotsToAssign.add(slotId);         // Add the slot back to available slots...
            log.info("Unparked vehicle {} from slot {}", vehicleNumber, slotId);
        } else {
            log.error("Vehicle {} not found in parking lot", vehicleNumber);
        }
    }


    public Integer getSlotByVehicleNumber(String vehicleNumber) throws VehicleNotFoundException {
        if(vehicleToSlotMap.containsKey(vehicleNumber)) {
            return vehicleToSlotMap.get(vehicleNumber);
        }
        throw new VehicleNotFoundException("Vehicle " + vehicleNumber + " not found in parking lot");
    }

}
