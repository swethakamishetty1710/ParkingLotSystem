package com.airtribe.parkinglotsystem.service;

import com.airtribe.parkinglotsystem.enums.VehicleType;
import com.airtribe.parkinglotsystem.strategy.PricingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PricingService {

    private final Map<String, PricingStrategy> pricingStrategies;

    public double calculateFee(VehicleType vehicleType,
                               LocalDateTime entryTime,
                               LocalDateTime exitTime) {

        PricingStrategy strategy =
                pricingStrategies.get(vehicleType.name());

        if (strategy == null) {
            throw new RuntimeException("No pricing strategy found");
        }

        return strategy.calculateFee(entryTime, exitTime);
    }
}