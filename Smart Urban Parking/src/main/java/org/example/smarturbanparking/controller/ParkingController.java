package org.example.smarturbanparking.controller;

import org.example.smarturbanparking.entity.ParkingSlot;
import org.example.smarturbanparking.service.ParkingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@CrossOrigin
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    // Owner add parking slot
    @PostMapping
    public ParkingSlot addSlot(@RequestBody ParkingSlot slot) {
        return parkingService.addParkingSlot(slot);
    }

    // Get all parking slots
    @GetMapping
    public List<ParkingSlot> getAllSlots() {
        return parkingService.getAllSlots();
    }

    // Get slot by ID
    @GetMapping("/{id}")
    public ParkingSlot getSlotById(@PathVariable Long id) {
        return parkingService.getSlotById(id);
    }
}