package com.airtribe.parkinglotsystem.service;

import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.enums.SpotStatus;
import com.airtribe.parkinglotsystem.enums.VehicleType;
import com.airtribe.parkinglotsystem.repository.ParkingSpotRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SpotAllocationService {

    private final ParkingSpotRepository parkingSpotRepository;

    @Transactional
    public ParkingSpot allocateSpot(VehicleType vehicleType) {

        ParkingSpot spot = parkingSpotRepository
                .findFirstByVehicleTypeAndStatus(
                        vehicleType,
                        SpotStatus.AVAILABLE
                )
                .orElseThrow(() -> new RuntimeException("No spot available"));

        spot.setStatus(SpotStatus.OCCUPIED);

        return parkingSpotRepository.save(spot);
    }
}
