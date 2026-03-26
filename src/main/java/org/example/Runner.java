package org.example;

import org.example.controller.WorkflowController;
import org.example.service.WorkflowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

@SpringBootApplication(proxyBeanMethods = false)
public class Runner implements CommandLineRunner {

    @Autowired
    private WorkflowService workflowService;

    public static void main(String[] args) {
        SpringApplication.run(Runner.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        workflowService.startProcess();
    }
}
