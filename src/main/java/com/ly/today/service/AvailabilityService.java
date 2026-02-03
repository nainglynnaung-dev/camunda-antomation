package com.ly.today.service;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class AvailabilityService implements JavaDelegate{
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        boolean available=true;
        execution.setVariable("flightAvailable",available);
    }
}
