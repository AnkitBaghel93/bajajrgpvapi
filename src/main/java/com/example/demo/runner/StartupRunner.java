package com.example.demo.runner;

import com.example.demo.models.WebhookResponse;
import com.example.demo.services.SqlSolutionService;
import com.example.demo.services.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    @Autowired
    private WebhookService webhookService;

    @Autowired
    private SqlSolutionService sqlSolutionService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Bajaj Finserv Health Challenge Started ===");

        // Step 1: Generate webhook
        System.out.println("Step 1: Generating webhook...");
        WebhookResponse webhookResponse = webhookService.generateWebhook();

        if (webhookResponse == null) {
            System.err.println("Failed to generate webhook. Exiting...");
            return;
        }

        // Step 2: Get SQL solution based on regNo
        System.out.println("\nStep 2: Determining SQL solution...");
        String regNo = "0101it221008";
        String sqlSolution = sqlSolutionService.getSolutionBasedOnRegNo(regNo);

        System.out.println("Final SQL Solution:");
        System.out.println(sqlSolution);

        // Step 3: Submit solution
        System.out.println("\nStep 3: Submitting solution...");
        webhookService.submitSolution(sqlSolution, webhookResponse.getAccessToken());

        System.out.println("=== Challenge Completed ===");
    }
}
