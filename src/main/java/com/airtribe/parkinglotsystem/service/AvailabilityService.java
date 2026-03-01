package com.airtribe.parkinglotsystem.service;

import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.enums.SpotStatus;
import com.airtribe.parkinglotsystem.repository.ParkingSpotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvailabilityService {

    private final ParkingSpotRepository parkingSpotRepository;

    public List<ParkingSpot> getAvailableSpots(Long lotId) {

        return parkingSpotRepository
                .findByParkingLotIdAndStatus(
                        lotId,
                        SpotStatus.AVAILABLE
                );
    }
}
