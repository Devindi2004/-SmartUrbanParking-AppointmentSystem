package org.example.smarturbanparking.service;


import org.example.smarturbanparking.entity.ParkingSlot;

import java.util.List;

public interface ParkingService {

    ParkingSlot addParkingSlot(ParkingSlot slot);

    List<ParkingSlot> getAllSlots();

    ParkingSlot getSlotById(Long id);
}