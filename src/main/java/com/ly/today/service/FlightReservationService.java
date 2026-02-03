package com.ly.today.service;

import com.ly.today.constant.ProcessStatus;
import com.ly.today.model.FlightReservation;
import com.ly.today.repo.FlightReservationRepository;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.task.Task;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FlightReservationService {

    private final FlightReservationRepository repository;
    private final RuntimeService runtimeService;

    private final TaskService taskService;

    public FlightReservation createReservation(String passengerName, String flightNumber, LocalDate date) {
        FlightReservation reservation = new FlightReservation();
        reservation.setPassengerName(passengerName);
        reservation.setFlightNumber(flightNumber);
        reservation.setFlightDate(date);
        reservation.setStatus(ProcessStatus.PENDING);
        repository.save(reservation);

        // Start Camunda process
        Map<String, Object> variables = new HashMap<>();
        variables.put("reservationId", reservation.getId());
        runtimeService.startProcessInstanceByKey("FlightReservationProcess", variables);

        return reservation;
    }

    public String complete(Long reservationId) {

        // 1️⃣ Find reservation from database
        FlightReservation reservation = repository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        // 2️⃣ Find the active Camunda task for this reservation
        Task task = taskService.createTaskQuery()
                .processVariableValueEquals("reservationId", reservationId)
                .singleResult();

        if (task == null) {
            return "No active task found for this reservation.";
        }

        // 3️⃣ Complete the task
        taskService.complete(task.getId());

        // 4️⃣ Update reservation status
        reservation.setStatus(ProcessStatus.APPROVE);
        repository.save(reservation);

        return "Reservation process completed successfully!";
    }

}
