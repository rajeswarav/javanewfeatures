package com.vegi.compfuture;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class DashboardDataService {

    @Async
    public CompletableFuture<Customer> getCustomer(String id) {
        // Simulate REST call or database lookup
        simulateDelay(300);
        System.out.println("Fetched customer on " + Thread.currentThread().getName());
        return CompletableFuture.completedFuture(new Customer(id, "Ravi Kumar"));
    }

    @Async
    public CompletableFuture<List<Order>> getOrders(String id) {
        simulateDelay(500);
        System.out.println("Fetched orders on " + Thread.currentThread().getName());
        return CompletableFuture.completedFuture(List.of(new Order("O101", "Laptop")));
    }

    @Async
    public CompletableFuture<PaymentSummary> getPayments(String id) {
        simulateDelay(400);
        System.out.println("Fetched payments on " + Thread.currentThread().getName());
        return CompletableFuture.completedFuture(new PaymentSummary(120000.50));
    }

    private void simulateDelay(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}
