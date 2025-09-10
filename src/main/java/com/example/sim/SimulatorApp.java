package com.example.sim;

import com.example.sim.domain.Order;
import com.example.sim.internal.InternalService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimulatorApp implements CommandLineRunner {

    private final InternalService internalService;

    public SimulatorApp(InternalService internalService) {
        this.internalService = internalService;
    }

    public static void main(String[] args) {
        SpringApplication.run(SimulatorApp.class, args);
    }

    @Override
    public void run(String... args) {
        Order order = internalService.createOrder("Laptop", 2);
        System.out.println("Order Created: " + order);

        Order shippedOrder = internalService.sendOrderTo3PL(order.getOrderId());
        System.out.println("Order Shipped: " + shippedOrder);
    }
}
