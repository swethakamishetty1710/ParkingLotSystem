package com.airtribe.parkinglotsystem.repository;


import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.enums.SpotStatus;
import com.airtribe.parkinglotsystem.enums.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {

    List<ParkingSpot> findByParkingLotId(Long parkingLotId);

    List<ParkingSpot> findByParkingLotIdAndStatus(
            Long parkingLotId,
            SpotStatus status
    );

    Optional<ParkingSpot> findFirstByVehicleTypeAndStatus(
            VehicleType vehicleType,
            SpotStatus status
    );
}