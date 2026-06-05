package com.system.parkinglot.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

@Slf4j

public class SlotLockManager {

    private Map<Integer, ReentrantLock> slotLocks = new HashMap<>();

    public boolean lockSlot(int slotId){

        slotLocks.putIfAbsent(slotId, new ReentrantLock());
        ReentrantLock lock = slotLocks.get(slotId);

        boolean locked = lock.tryLock();

        return locked;

    }


    public void unlockSlot(int slotId){
        ReentrantLock lock = slotLocks.get(slotId);
        if(lock != null && lock.isHeldByCurrentThread()){
            lock.unlock();
        }
    }

}

