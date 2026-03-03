package org.example.smarturbanparking.service.impl;


import org.example.smarturbanparking.entity.ParkingSlot;
import org.example.smarturbanparking.repository.ParkingSlotRepository;
import org.example.smarturbanparking.service.ParkingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingServiceImpl implements ParkingService {

    private final ParkingSlotRepository parkingSlotRepository;

    public ParkingServiceImpl(ParkingSlotRepository parkingSlotRepository) {
        this.parkingSlotRepository = parkingSlotRepository;
    }

    @Override
    public ParkingSlot addParkingSlot(ParkingSlot slot) {
        slot.setAvailable(true);
        return parkingSlotRepository.save(slot);
    }

    @Override
    public List<ParkingSlot> getAllSlots() {
        return parkingSlotRepository.findAll();
    }

    @Override
    public ParkingSlot getSlotById(Long id) {
        return parkingSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
    }
}