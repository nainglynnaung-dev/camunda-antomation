package com.ly.today.service;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class PaymentService implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {
           boolean paymentSuccess=true;
           execution.setVariable("paymentSuccess",paymentSuccess);
    }
}
