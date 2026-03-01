package com.airtribe.parkinglotsystem.strategy;

import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
@Component("BIKE")
public class BikePricingStrategy implements PricingStrategy {

    private static final double RATE_PER_HOUR = 10.0;

    @Override
    public double calculateFee(LocalDateTime entryTime, LocalDateTime exitTime) {

        long hours = Duration.between(entryTime, exitTime).toHours();
        hours = Math.max(1, hours);

        return hours * RATE_PER_HOUR;
    }
}