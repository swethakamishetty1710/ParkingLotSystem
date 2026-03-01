package com.airtribe.parkinglotsystem.entity;

import com.airtribe.parkinglotsystem.enums.VehicleType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Duration;
import java.time.LocalDateTime;

    @Entity
    @Data
    public class PricingModel {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Enumerated(EnumType.STRING)
        private VehicleType vehicleType;

        private Double hourlyRate;
    }

