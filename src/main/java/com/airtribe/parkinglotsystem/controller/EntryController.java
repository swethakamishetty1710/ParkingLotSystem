package com.airtribe.parkinglotsystem.controller;

import com.airtribe.parkinglotsystem.entity.Ticket;
import com.airtribe.parkinglotsystem.enums.VehicleType;
import com.airtribe.parkinglotsystem.service.EntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entry")
@RequiredArgsConstructor
public class EntryController {

    private final EntryService entryService;

    @PostMapping
    public Ticket checkIn(
            @RequestParam String licensePlate,
            @RequestParam VehicleType vehicleType
    ) {
        return entryService.checkIn(licensePlate, vehicleType);
    }
}