package com.airtribe.parkinglotsystem.controller;

import com.airtribe.parkinglotsystem.entity.ParkingLot;
import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.service.ParkingLotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parkinglot")
@RequiredArgsConstructor
public class ParkingLotController {

    private final ParkingLotService parkingLotService;

    @PostMapping
    public ParkingLot createLot(@RequestBody ParkingLot lot) {
        return parkingLotService.createParkingLot(lot);
    }

    @PostMapping("/{lotId}/spot")
    public ParkingSpot addSpot(
            @PathVariable Long lotId,
            @RequestBody ParkingSpot spot) {

        return parkingLotService.addSpot(lotId, spot);
    }
}