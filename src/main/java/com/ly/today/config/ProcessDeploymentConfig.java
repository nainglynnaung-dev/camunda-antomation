package com.ly.today.config;

import jakarta.annotation.PostConstruct;
import org.camunda.bpm.engine.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
public class ProcessDeploymentConfig {

    @Autowired
    private RepositoryService repositoryService;

    @PostConstruct
    public void deployProcess() {
        InputStream bpmnStream = getClass().getClassLoader()
                .getResourceAsStream("processes/FlightReservationProcess.bpmn");
        if (bpmnStream == null) {
            throw new RuntimeException("FlightReservationProcess.bpmn not found!");
        }

        repositoryService.createDeployment()
                .addClasspathResource("processes/FlightReservationProcess.bpmn")
                .deploy();
        System.out.println("FlightReservationProcess deployed successfully!");
    }
}
