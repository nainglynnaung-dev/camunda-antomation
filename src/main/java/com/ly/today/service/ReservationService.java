package com.ly.today.service;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class ReservationService implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
           String passengerName=(String) execution.getVariable("passengerName");
           String flightId=(String)execution.getVariable("flightId");
        System.out.println("Reservation for "+ passengerName + "on flight "+flightId);
    }
}
