package com.ly.today.model;

import com.ly.today.constant.ProcessStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;
    private String flightNumber;
    private LocalDate flightDate;
    @Enumerated(EnumType.STRING)
    private ProcessStatus status; // e.g., "PENDING", "CONFIRMED", "CANCELLED"
}
