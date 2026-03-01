package com.airtribe.parkinglotsystem.service;

import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.entity.Ticket;
import com.airtribe.parkinglotsystem.entity.Vehicle;
import com.airtribe.parkinglotsystem.enums.PaymentStatus;
import com.airtribe.parkinglotsystem.enums.SpotStatus;
import com.airtribe.parkinglotsystem.enums.VehicleType;
import com.airtribe.parkinglotsystem.repository.TicketRepository;
import com.airtribe.parkinglotsystem.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EntryService {

    private final SpotAllocationService spotAllocationService;
    private final TicketRepository ticketRepository;
    private final VehicleRepository vehicleRepository;

    @Transactional
    public Ticket checkIn(String licensePlate, VehicleType vehicleType) {

        // 1️⃣ Save Vehicle
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(licensePlate);
        vehicle.setVehicleType(vehicleType);
        vehicle = vehicleRepository.save(vehicle);

        // 2️⃣ Allocate Spot
        ParkingSpot spot = spotAllocationService.allocateSpot(vehicleType);

        spot.setStatus(SpotStatus.OCCUPIED);

        // 3️⃣ Create Ticket
        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setSpot(spot);
        ticket.setParkingLot(spot.getParkingLot());
        ticket.setEntryTime(LocalDateTime.now());
        ticket.setPaymentStatus(PaymentStatus.PENDING);

        return ticketRepository.save(ticket);
    }
}