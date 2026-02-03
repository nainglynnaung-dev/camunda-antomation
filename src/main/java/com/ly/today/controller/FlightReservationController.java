package com.ly.today.controller;

import com.ly.today.model.FlightReservation;
import com.ly.today.service.FlightReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class FlightReservationController {

    private final FlightReservationService service;

    @PostMapping
    public FlightReservation create(@RequestBody Map<String, String> payload) {
        return service.createReservation(
                payload.get("passengerName"),
                payload.get("flightNumber"),
                LocalDate.parse(payload.get("flightDate"))
        );
    }

    @PostMapping("/{id}/complete")
    public String completeReservation(@PathVariable("id") Long id) {
        return service.complete(id);
    }
}
