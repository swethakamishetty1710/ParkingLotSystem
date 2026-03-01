package com.airtribe.parkinglotsystem.controller;

import com.airtribe.parkinglotsystem.entity.Ticket;
import com.airtribe.parkinglotsystem.service.ExitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exit")
@RequiredArgsConstructor
public class ExitController {

    private final ExitService exitService;

    @PostMapping("/{ticketId}")
    public Ticket checkOut(@PathVariable Long ticketId) {
        return exitService.checkOut(ticketId);
    }
}