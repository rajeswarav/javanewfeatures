package com.vegi.compfuture;


import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardDataService dataService;

    public DashboardController(DashboardDataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping("/{customerId}")
    public CompletableFuture<DashboardResponse> getDashboard(@PathVariable String customerId) {

        CompletableFuture<Customer> customerFuture = dataService.getCustomer(customerId);
        CompletableFuture<List<Order>> orderFuture = dataService.getOrders(customerId);
        CompletableFuture<PaymentSummary> paymentFuture = dataService.getPayments(customerId);

        // Combine all results once completed
        return CompletableFuture.allOf(customerFuture, orderFuture, paymentFuture)
                .thenApply(_ -> new DashboardResponse(
                        customerFuture.join(),
                        orderFuture.join(),
                        paymentFuture.join()
                ));
    }
}


class Customer {
    String id, name;
    public Customer(String id, String name) { this.id = id; this.name = name; }
}

class Order {
    String id, item;
    public Order(String id, String item) { this.id = id; this.item = item; }
}

class PaymentSummary {
    double total;
    public PaymentSummary(double total) { this.total = total; }
}

class DashboardResponse {
    Customer customer;
    List<Order> orders;
    PaymentSummary payments;

    public DashboardResponse(Customer c, List<Order> o, PaymentSummary p) {
        this.customer = c; this.orders = o; this.payments = p;
    }
}

