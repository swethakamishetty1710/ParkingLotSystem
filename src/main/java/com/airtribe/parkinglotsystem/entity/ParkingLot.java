package com.airtribe.parkinglotsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.*;
@Entity
@Data
public class ParkingLot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "parkingLot", cascade = CascadeType.ALL)
    @JsonManagedReference
    @JsonIgnore
    private List<ParkingSpot> spots;

    @OneToMany(mappedBy = "parkingLot", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Ticket> tickets;

    public ParkingLot(Long id, String name, List<ParkingSpot> spots, List<Ticket> tickets) {
        this.id = id;
        this.name = name;
        this.spots = spots;
        this.tickets = tickets;
    }

    public ParkingLot() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }

    public void setSpots(List<ParkingSpot> spots) {
        this.spots = spots;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}