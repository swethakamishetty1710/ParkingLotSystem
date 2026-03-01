package com.airtribe.parkinglotsystem.service;

import com.airtribe.parkinglotsystem.entity.ParkingLot;
import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.enums.SpotStatus;
import com.airtribe.parkinglotsystem.repository.ParkingLotRepository;
import com.airtribe.parkinglotsystem.repository.ParkingSpotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class ParkingLotService {

    private final ParkingLotRepository parkingLotRepository;
    private final ParkingSpotRepository parkingSpotRepository;

    public ParkingLot createParkingLot(ParkingLot lot) {
        return parkingLotRepository.save(lot);
    }

    public ParkingSpot addSpot(Long lotId, ParkingSpot spot) {

        ParkingLot lot = parkingLotRepository.findById(lotId)
                .orElseThrow(() -> new RuntimeException("Lot not found"));

        spot.setParkingLot(lot);
        spot.setStatus(SpotStatus.AVAILABLE);

        return parkingSpotRepository.save(spot);
    }
}