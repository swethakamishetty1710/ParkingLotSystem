package com.airtribe.parkinglotsystem.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EntryPanel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String panelName;

    @ManyToOne
    @JoinColumn(name = "parking_lot_id")
    private ParkingLot parkingLot;
}
