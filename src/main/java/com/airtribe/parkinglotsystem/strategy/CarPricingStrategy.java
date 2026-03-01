package com.airtribe.parkinglotsystem.strategy;

import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component("CAR")
public class CarPricingStrategy implements PricingStrategy {

    private static final double RATE_PER_HOUR = 20.0;

    @Override
    public double calculateFee(LocalDateTime entryTime, LocalDateTime exitTime) {

        long hours = Duration.between(entryTime, exitTime).toHours();
        hours = Math.max(1, hours); // minimum 1 hour

        return hours * RATE_PER_HOUR;
    }
}