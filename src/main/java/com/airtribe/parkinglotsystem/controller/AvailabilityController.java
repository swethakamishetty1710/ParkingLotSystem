package com.airtribe.parkinglotsystem.controller;

import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.service.AvailabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/availability")
@RequiredArgsConstructor
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    @GetMapping("/{lotId}")
    public List<ParkingSpot> getAvailableSpots(@PathVariable Long lotId) {
        return availabilityService.getAvailableSpots(lotId);
    }
}