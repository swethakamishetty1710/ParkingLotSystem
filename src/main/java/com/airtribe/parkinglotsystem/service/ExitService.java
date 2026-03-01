package com.airtribe.parkinglotsystem.service;

import com.airtribe.parkinglotsystem.entity.ParkingSpot;
import com.airtribe.parkinglotsystem.entity.Ticket;
import com.airtribe.parkinglotsystem.enums.SpotStatus;
import com.airtribe.parkinglotsystem.repository.ParkingSpotRepository;
import com.airtribe.parkinglotsystem.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ExitService {

    private final TicketRepository ticketRepository;
    private final PricingService pricingService;
    private final PaymentService paymentService;
    private final ParkingSpotRepository parkingSpotRepository;

    @Transactional
    public Ticket checkOut(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setExitTime(LocalDateTime.now());

        double fee = pricingService.calculateFee(
                ticket.getVehicle().getVehicleType(),   //  FIXED
                ticket.getEntryTime(),
                ticket.getExitTime()
        );

        ticket.setFee(fee);

        paymentService.processPayment(fee);

        ParkingSpot spot = ticket.getSpot();
        spot.setStatus(SpotStatus.AVAILABLE);

        parkingSpotRepository.save(spot);

        return ticketRepository.save(ticket);
    }
}