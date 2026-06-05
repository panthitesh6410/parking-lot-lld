package com.system.parkinglot.entities;

import com.system.parkinglot.enums.SlotStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class Slot {
    private int slotId;
    private Vehicle vehicle;
    private SlotStatus slotStatus;

    public Slot(int slotId, SlotStatus slotStatus) {
        this.slotId = slotId;
        this.slotStatus = slotStatus;
    }
}
